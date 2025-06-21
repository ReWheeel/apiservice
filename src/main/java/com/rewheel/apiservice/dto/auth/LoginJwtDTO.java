package com.rewheel.apiservice.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginJwtDTO {
    private String token;
    @Schema(description = "Milliseconds", example = "86400000")
    private long expiresIn;
}
