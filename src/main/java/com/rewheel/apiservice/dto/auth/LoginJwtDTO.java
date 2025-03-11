package com.rewheel.apiservice.dto.auth;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class LoginJwtDTO {
    private String token;
    private long expiresIn;

}
