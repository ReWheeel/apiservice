package com.rewheel.apiservice.controllers;

import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.dto.auth.LoginJwtDTO;
import com.rewheel.apiservice.enums.UserRole;
import com.rewheel.apiservice.service.AuthenticationService;
import com.rewheel.apiservice.service.JwtService;
import com.rewheel.apiservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.DefaultOAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/oauth2")
public class Oauth2Controller {
    private final JwtService jwtService;
    private final AuthenticationService authenticationService;
    private final UserService userService;

    public Oauth2Controller(JwtService jwtService, AuthenticationService authenticationService, UserService userService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
        this.userService = userService;
    }
    @GetMapping("/success")
    public LoginJwtDTO user(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not authenticated");
        }

        String email = principal.getAttribute("email");
        String photo = principal.getAttribute("picture");
        String name = principal.getAttribute("name");
        String nickname = principal.getAttribute("given_name");
        UserDTO user = UserDTO.builder()
                .email(email)
                .photo(photo)
                .name(name)
                .role(UserRole.USER)
                .nickname(nickname)
                .build();
        System.out.println("User Attributes: " + principal.getAttributes());
        return  authenticationService.oauth2Authenticate(user);
    }
}