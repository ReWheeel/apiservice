package com.rewheel.apiservice.serviceImpl;


import com.rewheel.apiservice.dto.auth.LoginUserDTO;
import com.rewheel.apiservice.dto.auth.RegisterDTO;
import com.rewheel.apiservice.entity.Suscription;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.enums.PaymentMethod;
import com.rewheel.apiservice.enums.TypePlan;
import com.rewheel.apiservice.mapper.UserMapper;
import com.rewheel.apiservice.repository.SuscriptionRepository;
import com.rewheel.apiservice.repository.UserRepository;
import com.rewheel.apiservice.service.AuthenticationService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final SuscriptionRepository suscriptionRepository;

    public AuthenticationServiceImpl(
            UserRepository userRepository,
            AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder,
            SuscriptionRepository suscriptionRepository) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.suscriptionRepository = suscriptionRepository;
    }

    @Override
    public User signup(RegisterDTO input) {
        if (userRepository.findByEmail(input.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
        }
        input.setPassword(passwordEncoder.encode(input.getPassword()));
        User user = UserMapper.mapRegisterToEntity(input);

        UUID SUSCRIPTION_BASIC_UNIVERSAL = UUID.fromString("b2d68a5b-8d9f-4b24-8c75-3f620aa76029");
        Suscription suscription = suscriptionRepository.findByUuid(SUSCRIPTION_BASIC_UNIVERSAL)
                                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Suscription not found"))
                ;
        user.setSuscription(suscription);
        User savedUser = userRepository.save(user);
        return savedUser;
    }

    @Override
    public User authenticate(LoginUserDTO input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getEmail(),
                        input.getPassword()
                )
        );

        return userRepository.findByEmail(input.getEmail())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));
    }
}
