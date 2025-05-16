package com.rewheel.apiservice.entity;


import com.rewheel.apiservice.enums.UserRole;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.GrantedAuthority;
import java.util.Collection;

public class CustomUser extends User {

    private final UserRole role;

    public CustomUser(String username, String password, Collection<? extends GrantedAuthority> authorities, UserRole role) {
        super(username, password, authorities);
        this.role = role;
    }

    public UserRole getRole() {
        return role;
    }
}