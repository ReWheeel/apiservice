package com.rewheel.apiservice.controllers;

import com.rewheel.apiservice.exception.ErrorDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Authentication", description = "Sign up, login and current user")
@RestController
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    private final UserService userService;

    public AuthenticationController( AuthenticationService authenticationService, UserService userService) {
        this.authenticationService = authenticationService;
        this.userService = userService;
    }

    @Operation(summary = "Create an account")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "409", description = "The email is already registered", content = @Content(schema = @Schema(implementation = ErrorDetails.class)))
    @SecurityRequirements
    @PostMapping("/signup")
    public ResponseEntity<UserDTO> register(@Valid @RequestBody RegisterDTO registerUserDto) {
        UserDTO registeredUser = authenticationService.signup(registerUserDto);
        return ResponseEntity.ok(registeredUser);
    }

    @Operation(summary = "Log in and get a token")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "401", description = "Wrong email or password", content = @Content(schema = @Schema(implementation = ErrorDetails.class)))
    @SecurityRequirements
    @PostMapping("/login")
    public ResponseEntity<LoginJwtDTO> authenticate(@Valid @RequestBody LoginUserDTO loginUserDto, HttpServletResponse response) {
        LoginJwtDTO authenticatedUser = authenticationService.authenticate(loginUserDto);

        return ResponseEntity.ok(authenticatedUser);
    }

    @Operation(summary = "Get the current user")
    @GetMapping("/me")
    public ResponseEntity<UserDTO> getMe(@Parameter(hidden = true) @RequestHeader("Authorization") String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(401).build();
        }
        UserDTO user = authenticationService.me(authHeader);
        return ResponseEntity.ok(user);
    }

}
