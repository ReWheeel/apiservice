package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.entity.CustomUser;
import com.rewheel.apiservice.enums.UserRole;
import com.rewheel.apiservice.service.JwtService;
import com.rewheel.apiservice.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class JwtServiceImpl implements JwtService {

    private final JwtUtils jwtUtils;

    @Value("${security.jwt.expiration}")
    private long jwtExpiration;

    public JwtServiceImpl(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    @Override
    public String extractUsername(String token) {
        return jwtUtils.extractClaim(token, Claims::getSubject);
    }
    @Override
    public String generateToken(UserDetails userDetails) {
        return generateToken(new HashMap<>(), userDetails);
    }

//    @Override
//    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
//        return jwtUtils.buildToken(extraClaims, userDetails.getUsername(), jwtExpiration);
//    }
    @Override
    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
        if (userDetails instanceof CustomUser user) {
            extraClaims.put("role", user.getRole().name());
        }
        return jwtUtils.buildToken(extraClaims, userDetails.getUsername(), jwtExpiration);
    }


    @Override
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername())) && !jwtUtils.isTokenExpired(token);
    }

    @Override
    public long getExpirationTime() {
        return jwtExpiration;
    }

    //* This  methods its not used, but its here for future use
//    @Override
//    public String extractRole(String token) {
//        return jwtUtils.extractClaim(token, claims -> claims.get("role", String.class));
//    }


}
