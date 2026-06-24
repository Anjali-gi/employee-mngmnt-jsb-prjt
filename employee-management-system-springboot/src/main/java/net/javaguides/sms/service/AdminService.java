package net.javaguides.sms.service;

import net.javaguides.sms.entity.Admin;

public interface AdminService {
    Admin register(Admin admin);
    Admin validateLogin(String username, String password);
    boolean usernameExists(String username);
}
