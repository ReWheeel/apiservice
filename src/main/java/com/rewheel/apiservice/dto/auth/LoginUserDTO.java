package com.rewheel.apiservice.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginUserDTO {

    @Schema(example = "demo@rewheel.app")
    @NotBlank
    @Email
    private String email;
    @Schema(example = "Demo1234")
    @NotBlank
    private String password;

}
