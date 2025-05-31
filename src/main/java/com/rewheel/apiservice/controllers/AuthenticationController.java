package com.rewheel.apiservice.controllers;

import jakarta.validation.Valid;
import static com.rewheel.apiservice.common.ApiConstant.AUTH_BASE_PATH;

import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.dto.auth.LoginUserDTO;
import com.rewheel.apiservice.dto.auth.RegisterDTO;
import com.rewheel.apiservice.dto.auth.LoginJwtDTO;
import com.rewheel.apiservice.service.AuthenticationService;
import com.rewheel.apiservice.service.JwtService;
import com.rewheel.apiservice.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RequestMapping(AUTH_BASE_PATH)
@RestController
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    private final UserService userService;

    public AuthenticationController( AuthenticationService authenticationService, UserService userService) {
        this.authenticationService = authenticationService;
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserDTO> register(@Valid @RequestBody RegisterDTO registerUserDto) {
        UserDTO registeredUser = authenticationService.signup(registerUserDto);
        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginJwtDTO> authenticate(@Valid @RequestBody LoginUserDTO loginUserDto, HttpServletResponse response) {
        LoginJwtDTO authenticatedUser = authenticationService.authenticate(loginUserDto);

        return ResponseEntity.ok(authenticatedUser);
    }

    @GetMapping("/me")
    public ResponseEntity<UserDTO> getMe(@RequestHeader("Authorization") String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(401).build();
        }
        UserDTO user = authenticationService.me(authHeader);
        return ResponseEntity.ok(user);
    }

}
