package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import com.rewheel.apiservice.enums.PaymentMethod;
import com.rewheel.apiservice.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import lombok.experimental.SuperBuilder;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@Entity
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Table(name = "users")
public class User extends BaseEntity implements UserDetails {
    @Column(unique = true, length = 36)
    private String nickname;

    @Column(unique = false)
    private String name;

    @Column(unique = true)
    private String email;

    @Column(unique = false, length = 60, nullable = true)
    private String password;

    @Column(unique = true, nullable = true)
    private String phone;

    @Column(unique = false, nullable = true, columnDefinition = "default 0")
    private Integer points = 0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role = UserRole.USER;

    @Enumerated(EnumType.STRING)
    private PaymentMethod payment;


//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return List.of();
//    }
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

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Transaction> transactions;

    @ManyToOne
    @JoinColumn(name = "suscription_uuid", referencedColumnName = "uuid")
    private Suscription suscription;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Route> routes;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Friendship> friendships;



}
