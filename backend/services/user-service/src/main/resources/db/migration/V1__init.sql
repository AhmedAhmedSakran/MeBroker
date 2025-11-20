CREATE DATABASE mebroker_users_db;

-- Defines the different roles available in the system.
CREATE TABLE system_roles (
    role_id INT AUTO_INCREMENT PRIMARY KEY,
    role_title VARCHAR(100),
    role_description VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE,
	sort_order INT NOT NULL DEFAULT 0,
    
	-- Timestamps
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
	
	-- foreign key constraint
	created_by INT NOT NULL DEFAULT 0, -- 0 means Admin role
	updated_by INT NULL
);

-- Stores core user account information.
CREATE TABLE users (
	user_id INT AUTO_INCREMENT PRIMARY KEY,
	country_id INT NOT NULL,
	role_id INT NOT NULL,  -- This is INT, foreign key to system_roles
	user_name VARCHAR(100),
	email VARCHAR(100) UNIQUE,
	password_hash VARCHAR(255),
	phone VARCHAR(20) UNIQUE,
	license_number VARCHAR(50),
	attachment_file_id INT NOT NULL, -- profile_photo
	last_order_at TIMESTAMP NULL,
	is_active BOOLEAN DEFAULT TRUE,
	have_broker BIT NOT NULL DEFAULT 0, -- 1 = Have Broker, 0 = No Broker
	
	-- Timestamps
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
	
	-- foreign key constraint
	created_by INT NOT NULL DEFAULT 1, -- 1 means Admin role
	updated_by INT NULL,
	
	-- Foreign key constraints
	FOREIGN KEY (role_id) REFERENCES system_roles(role_id) ON DELETE CASCADE,
	FOREIGN KEY (created_by) REFERENCES users(user_id) ON DELETE CASCADE,
	FOREIGN KEY (updated_by) REFERENCES users(user_id) ON DELETE CASCADE
);


-- First, insert system roles (with created_by = 0 to break circular dependency temporarily)
INSERT INTO system_roles (role_title, role_description, sort_order, created_by)
VALUES
('Admin', 'Admin manages the overall platform, including users, and all system configurations.', 1, 0),
('Broker', 'Broker recommends clients to use the platform''s services.', 2, 0),
('Client', 'The user can book any available services, and after booking a service, they have the option to update their account to Broker. Additionally, they can invite their network to use the app.', 3, 0),
('Provider', 'Provides all the services and additional services he can do.', 4, 0),
('Shop Owner', 'Creates only coupons related to his items for discounts and follows up on users who have his card, with statistics for used coupons.', 5, 0),
('Branch Manager', 'Controls all users and services related to his branch.', 6, 0),
('car cleaner worker', 'Controls all users orders related to Car Wash Management service.', 7, 0);

-- Insert Admin user first (using role_id = 1 which references the Admin role)
INSERT INTO users (country_id, role_id, user_name, email, password_hash, phone, license_number, attachment_file_id, created_by)
VALUES (1, 1, 'System Administrator', 'admin@carplatform.com', '$2a$12$hashed_password_admin', '+966500000001', 'ADMIN001', 1, 1);

-- Now update system_roles to set proper created_by (admin user_id = 1)
UPDATE system_roles SET created_by = 1;

-- Insert remaining users with proper role_id foreign keys
INSERT INTO users (country_id, role_id, user_name, email, password_hash, phone, license_number, attachment_file_id, have_broker, created_by) VALUES
-- Broker (role_id = 2)
(1, 2, 'Ahmed Broker', 'ahmed.broker@example.com', '$2a$12$hashed_password_broker', '+966500000002', 'BROKER001', 2, 0, 1),

-- Client (role_id = 3)
(1, 3, 'Mohammed Client', 'mohammed.client@example.com', '$2a$12$hashed_password_client', '+966500000003', 'CLIENT001', 3, 1, 1),

-- Provider (role_id = 4)
(1, 4, 'Khalid Provider', 'khalid.provider@example.com', '$2a$12$hashed_password_provider', '+966500000004', 'PROVIDER001', 4, 0, 1),

-- Shop Owner (role_id = 5)
(1, 5, 'Sarah ShopOwner', 'sarah.shop@example.com', '$2a$12$hashed_password_shop', '+966500000005', 'SHOP001', 5, 0, 1),

-- Branch Manager (role_id = 6)
(1, 6, 'Fahad BranchManager', 'fahad.branch@example.com', '$2a$12$hashed_password_branch', '+966500000006', 'BRANCH001', 6, 0, 1),

-- Car Cleaner Worker (role_id = 7)
(1, 7, 'Ali Cleaner', 'ali.cleaner@example.com', '$2a$12$hashed_password_cleaner', '+966500000007', 'CLEANER001', 7, 0, 1);


-- Users can have multiple roles, each of which can be activated or deactivated.
-- Shop Owner & Branch Manager roles will be added manually
CREATE TABLE users_with_roles (
  users_with_role_id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  role_id INT NOT NULL,
  is_active BOOLEAN DEFAULT TRUE,
  is_deleted BOOLEAN DEFAULT TRUE,
  
  -- Timestamps
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  deleted_at TIMESTAMP NULL,
  
  created_by INT NOT NULL,
  updated_by INT NULL,
  deleted_by INT NULL,

  -- Unique constraint to prevent duplicate role assignments
  CONSTRAINT uq_users_with_roles UNIQUE (user_id, role_id),

  -- FOREIGN KEY constraint
  FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
  FOREIGN KEY (role_id) REFERENCES system_roles(role_id) ON DELETE CASCADE,
  FOREIGN KEY (created_by) REFERENCES users(user_id) ON DELETE CASCADE,
  FOREIGN KEY (updated_by) REFERENCES users(user_id) ON DELETE CASCADE,
  FOREIGN KEY (deleted_by) REFERENCES users(user_id) ON DELETE CASCADE
);

-- A junction table linking broker with their users.
CREATE TABLE user_with_broker (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    broker_id INT,
    
	-- Timestamps
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  
    created_by INT NOT NULL COMMENT 'User ID who created the record',
    updated_by INT NULL COMMENT 'User ID who last updated the record',
    
	-- FOREIGN KEY
	FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (broker_id) REFERENCES users(user_id) ON DELETE CASCADE,
	FOREIGN KEY (created_by) REFERENCES users(user_id) ON DELETE CASCADE,
	FOREIGN KEY (updated_by) REFERENCES users(user_id) ON DELETE CASCADE,
		
	-- Ensures that latitude and longitude are unique to prevent duplicate locations
    CONSTRAINT uq_user_with_broker UNIQUE (user_id, broker_id)
);

-- Table for managing OTP (One-Time Passwords)
CREATE TABLE user_otps (
    otp_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,                -- Links OTP to a user
    otp_code VARCHAR(10) NOT NULL,       -- OTP value (numeric or alphanumeric)
    otp_type VARCHAR(50) NOT NULL,       -- e.g., 'phone_verification', 'email_verification', 'password_reset'
    expires_at TIMESTAMP NOT NULL,       -- Expiry date & time for OTP
    is_used BOOLEAN DEFAULT FALSE,       -- Marks if OTP was used
    attempt_count INT DEFAULT 0,         -- To track failed attempts

    -- Timestamps
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    created_by INT DEFAULT 1,
    updated_by INT NULL,

    -- Foreign keys
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (created_by) REFERENCES users(user_id) ON DELETE SET NULL,
    FOREIGN KEY (updated_by) REFERENCES users(user_id) ON DELETE SET NULL
);

-- Index for faster lookup when validating OTP
CREATE INDEX idx_user_otp_lookup ON user_otps (user_id, otp_code, otp_type, is_used);

CREATE TABLE user_tokens (
    token_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    token_value VARCHAR(500) NOT NULL,  -- your JWT or token string
    expires_at TIMESTAMP NOT NULL,      -- when the token expires
    is_revoked BOOLEAN DEFAULT FALSE,   -- for logout / invalidation

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);