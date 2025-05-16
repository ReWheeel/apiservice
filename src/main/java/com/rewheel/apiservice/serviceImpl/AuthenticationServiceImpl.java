package com.rewheel.apiservice.serviceImpl;


import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.dto.auth.LoginJwtDTO;
import com.rewheel.apiservice.dto.auth.LoginUserDTO;
import com.rewheel.apiservice.dto.auth.RegisterDTO;
import com.rewheel.apiservice.entity.Suscription;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.repository.SuscriptionRepository;
import com.rewheel.apiservice.repository.UserRepository;
import com.rewheel.apiservice.service.AuthenticationService;
import com.rewheel.apiservice.service.JwtService;
import com.rewheel.apiservice.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import com.rewheel.apiservice.mapper.UserMapper;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;
    private final SuscriptionRepository suscriptionRepository;
    private final UserService userService;

    public AuthenticationServiceImpl(
            JwtService jwtService,
            UserRepository userRepository,
            AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder,
            SuscriptionRepository suscriptionRepository, UserService userService) {
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.suscriptionRepository = suscriptionRepository;
        this.userService = userService;
    }

    @Override
    public User signup(RegisterDTO input) {
        if (userRepository.findByEmail(input.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
        }
        if(input.getPassword() != null || !input.getPassword().isEmpty()){
            input.setPassword(passwordEncoder.encode(input.getPassword()));
        }
        User user = UserMapper.mapRegisterToEntity(input);
        UUID SUSCRIPTION_BASIC_UNIVERSAL = UUID.fromString("b2d68a5b-8d9f-4b24-8c75-3f620aa76029");
        Suscription suscription = suscriptionRepository.findByUuid(SUSCRIPTION_BASIC_UNIVERSAL)
                                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Suscription not found"));
        user.setSuscription(suscription);
        User savedUser = userRepository.save(user);
        return savedUser;
    }

    @Override
    public LoginJwtDTO authenticate(LoginUserDTO input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getEmail(),
                        input.getPassword()
                )
        );
        return getJwtToken(input);
    }

    public LoginJwtDTO getJwtToken(LoginUserDTO user) {
        User authenticatedUser = userRepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password")
                );
        String jwtToken = jwtService.generateToken(authenticatedUser);
        //! For the moment we are not using cookies
        //! We are using the Authorization header because it is more secure and mobile not support cookies
        //! or not is the best way to use it
        //! Uncomment the following code to use cookies
        //! (Oliver)
//        Cookie cookie = new Cookie("jwtToken", jwtToken);
//        cookie.setHttpOnly(true);
//        cookie.setSecure(true);
//        cookie.setPath("/");
//        cookie.setMaxAge(7 * 24 * 60 * 60);
//        response.addCookie(cookie);

        return LoginJwtDTO.builder()
                .token(jwtToken)
                .expiresIn(jwtService.getExpirationTime())
                .build();
    }

    @Override
    public UserDTO me(String authHeader) {
        String token = authHeader.substring(7);
        String email = jwtService.extractUsername(token);
        UserDTO user = userService.getMeByEmail(email);

        return user;
    }

    @Override
    public LoginJwtDTO oauth2Authenticate(UserDTO userDTO) {
        User user = userRepository.findByEmail(userDTO.getEmail())
                .orElseGet(
                        () -> {
                            return UserMapper.mapToEntity(userService.createUser(userDTO));
                        }
                );
        LoginUserDTO loginUserDTO = LoginUserDTO.builder().email(user.getEmail()).build();
        return  getJwtToken(loginUserDTO);
    }


}
