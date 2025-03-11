package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.auth.LoginUserDTO;
import com.rewheel.apiservice.dto.auth.RegisterDTO;
import com.rewheel.apiservice.entity.User;

public interface AuthenticationService {
    User signup(RegisterDTO input);
    User authenticate(LoginUserDTO input);
}
