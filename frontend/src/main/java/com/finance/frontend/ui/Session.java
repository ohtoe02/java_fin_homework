package com.finance.frontend.ui;

import com.finance.frontend.dto.UserDto;

public class Session {
    private static UserDto currentUser;
    
    public static void setCurrentUser(UserDto user) {
        currentUser = user;
    }
    
    public static UserDto getCurrentUser() {
        return currentUser;
    }
    
    public static boolean isAdmin() {
        return currentUser != null && "ADMIN".equals(currentUser.getRole().name());
    }
}
