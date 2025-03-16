package com.rewheel.apiservice.dto;

import com.rewheel.apiservice.enums.PaymentMethod;
import com.rewheel.apiservice.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private UUID uuid;
    private String nickname;
    private String name;
    private String email;
    //! For security reasons, password should not be returned in the response
//    private String password;
    private String phone;
    private Integer points;
    private UserRole role;
    private PaymentMethod payment;


}
