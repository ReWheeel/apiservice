package com.rewheel.apiservice.dto;

import com.rewheel.apiservice.enums.FriendshipStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FriendshipDTO {
    private UserDTO user;
    private UserDTO friend;
    private String status;
    private FriendshipStatus friendship;


}
