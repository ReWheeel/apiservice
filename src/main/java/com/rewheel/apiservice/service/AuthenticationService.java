package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.dto.auth.LoginJwtDTO;
import com.rewheel.apiservice.dto.auth.LoginUserDTO;
import com.rewheel.apiservice.dto.auth.RegisterDTO;
import com.rewheel.apiservice.entity.User;

public interface AuthenticationService {
    User signup(RegisterDTO input);
    LoginJwtDTO authenticate(LoginUserDTO input);

    UserDTO me(String authHeader);
    LoginJwtDTO oauth2Authenticate(UserDTO user);

}
