//domain/repository/custom/UserRepositoryCustom.java
package com.thewinnersolutions.mebroker.user_service.domain.repository.custom;

import com.thewinnersolutions.mebroker.user_service.domain.entity.User;
import java.util.List;

public interface UserRepositoryCustom {

    // Advanced user search
    List<User> findUsersByAdvancedCriteria(String searchTerm, Integer roleId, Boolean isActive, Boolean haveBroker);

    // User statistics
    UserStatistics getUserStatistics();

    // Bulk update
    int bulkUpdateUserStatus(List<Long> userIds, Boolean isActive);

    class UserStatistics {
        public long totalUsers;
        public long activeUsers;
        public long usersWithBroker;
        public long recentUsers; // Registered in the last 30 days
    }
}