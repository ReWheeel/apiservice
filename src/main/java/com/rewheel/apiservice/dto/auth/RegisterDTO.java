package com.rewheel.apiservice.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterDTO {

    @Schema(example = "Ana Torres")
    @NotBlank
    private String name;
    @Schema(example = "ana@example.com")
    @NotBlank
    @Email
    private String email;
    @Schema(example = "Password123")
    @NotBlank
    @Size(min = 8, max = 72)
    private String password;

}
