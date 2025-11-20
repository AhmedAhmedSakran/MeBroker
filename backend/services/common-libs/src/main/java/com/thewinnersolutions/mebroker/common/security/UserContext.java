package com.thewinnersolutions.mebroker.common.security;

import lombok.Data;
import java.util.List;

// هذا الكلاس هو مجرد نموذج بيانات (Data Object)
// يستخدم لنقل معلومات المستخدم المُصادَق عليه
// من API Gateway إلى الخدمات الداخلية.

@Data
public class UserContext {
    private Long userId;
    private String username;
    private List<String> roles;
    private boolean isAuthenticated = true;
}