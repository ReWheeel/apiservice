package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import com.rewheel.apiservice.enums.PaymentMethod;
import com.rewheel.apiservice.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigInteger;
import java.util.List;
import lombok.experimental.SuperBuilder;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.Collection;
import java.util.UUID;

@Entity
@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User extends BaseEntity implements UserDetails {

    @Column(unique = true, length = 36)
    private String nickname;

    @Column(unique = false)
    private String name;

    @Column(unique = true)
    private String email;

    @Column(unique = false, length = 60, nullable = true)
    @JsonIgnore
    private String password;

    @Column(unique = true, nullable = true, length = 11)
    private String phone;

    @Column(unique = false, nullable = true)
    private String photo;

    @Column(columnDefinition = "BIGINT DEFAULT 0")
    @Builder.Default
    private BigInteger points = BigInteger.valueOf(0);

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private UserRole role = UserRole.USER;



    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(() -> "ROLE_" + role.name());
    }


    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }

    public UserRole getRole() {
        return role;
    }


    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Transaction> transactions;

    @ManyToOne
    @JoinColumn(name = "suscription_uuid", referencedColumnName = "uuid")
    private Suscription suscription;


    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Route> routes;

    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Friendship> friendships;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//    @JsonIgnore
    private List<UserEvent> userEvents;


}
