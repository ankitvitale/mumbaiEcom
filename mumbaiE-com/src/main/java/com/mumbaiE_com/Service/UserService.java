package com.mumbaiE_com.Service;

import com.mumbaiE_com.DTO.UserDto.UserResponse;
import com.mumbaiE_com.Entity.Admin;
import com.mumbaiE_com.Entity.Role;
import com.mumbaiE_com.Entity.User;
import com.mumbaiE_com.Repository.AdminRepository;
import com.mumbaiE_com.Repository.RoleDao;
import com.mumbaiE_com.Repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserService {
    @Autowired
    private RoleDao roleDao;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AdminRepository adminDao;

    @Autowired
    private UserRepository userDao;

    public void initRoleAndUser() {
        if (!roleDao.existsById("Admin")) {
            Role adminRole = new Role();
            adminRole.setRoleName("Admin");
            adminRole.setRoleDescription("Admin role");
            roleDao.save(adminRole);
        }
        if (!roleDao.existsById("User")) {
            Role userRole = new Role();
            userRole.setRoleName("User");
            userRole.setRoleDescription("User role");
            roleDao.save(userRole);
        }

    }

    public Admin registerAdmin(Admin admin) {
        Role role = roleDao.findById("Admin").get();
        Set<Role> userRoles = new HashSet<>();
        userRoles.add(role);
        admin.setRole(userRoles);
        admin.setPassword(getEncodedPassword(admin.getPassword()));

        adminDao.save(admin);
        return admin;
    }

    public String getEncodedPassword(String password) {
        return passwordEncoder.encode(password);
    }

    public User registeruser(User user) {
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }

        Role role = roleDao.findById("User").orElseThrow(() -> new RuntimeException("Role not found"));
        Set<Role> userRoles = new HashSet<>();
        userRoles.add(role);
        user.setRole(userRoles);

        user.setPassword(getEncodedPassword(user.getPassword())); // Ensure password is valid
        userDao.save(user);
        return user;
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = userDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));

        // clear roles first (to delete entries from user_role)
        user.getRole().clear();
        userDao.save(user);

        // now delete user
        userDao.delete(user);
    }


    public List<UserResponse> getAllUser() {
        List<User> users=userDao.findAll();
        return users.stream()
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getPhone()
                ))
                .collect(Collectors.toList());
    }
}