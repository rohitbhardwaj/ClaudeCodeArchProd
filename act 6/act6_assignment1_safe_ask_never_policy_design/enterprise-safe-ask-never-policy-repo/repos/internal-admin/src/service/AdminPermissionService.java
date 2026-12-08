package com.enterprise.admin.service;

public class AdminPermissionService {
    public boolean canAccess(String role) {
        return "ADMIN".equals(role);
    }
}
