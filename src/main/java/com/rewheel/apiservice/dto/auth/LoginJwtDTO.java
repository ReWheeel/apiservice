package com.rewheel.apiservice.dto.auth;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginJwtDTO {
    private String token;
    private long expiresIn;
}
