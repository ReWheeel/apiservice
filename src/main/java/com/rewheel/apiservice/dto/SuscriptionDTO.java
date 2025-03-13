package com.rewheel.apiservice.dto;

import com.rewheel.apiservice.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SuscriptionDTO {
    private String plan;
    private String payment;
    private String description;
    private String price;
    private String start_date;
    private String end_date;

    private List<User> users;
    private List<EventDTO> events;
}
