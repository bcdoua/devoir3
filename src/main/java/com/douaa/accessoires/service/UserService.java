package com.douaa.accessoires.service;

import com.douaa.accessoires.entities.Role;
import com.douaa.accessoires.entities.User;

public interface UserService {
    void deleteAllUsers();
    void deleteAllRoles();
    User saveUser(User user);
    User findUserByUsername(String username);
    Role addRole(Role role);
    User addRoleToUser(String username, String rolename);
}