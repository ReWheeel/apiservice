package com.rewheel.apiservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.rewheel.apiservice.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private UUID uuid;
    private String nickname;
    private String name;
    private String email;
    @Schema(accessMode = Schema.AccessMode.WRITE_ONLY)
    private String password = null;
    //! For security reasons, password should not be returned in the response
//    private String password;
    private String phone;
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private BigInteger points;
    private String photo;
    private UserRole role;

    private SuscriptionDTO suscription;
    private List<RouteDTO> routes;
    private List<FriendshipDTO> friendships;

    private List<UserEventDTO> userEvents;
    private List<EventDTO> events; 

}
