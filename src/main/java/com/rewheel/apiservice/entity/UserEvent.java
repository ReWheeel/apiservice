package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.Date;

@Entity
@Table(name = "user_events")
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class UserEvent extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "user_uuid", referencedColumnName = "uuid")
    @ToString.Exclude
    @JsonIgnore
    private User user;

    @ManyToOne
    @JoinColumn(name = "event_uuid", referencedColumnName = "uuid")
    @ToString.Exclude
    @JsonIgnore
    private Event event;


//    private String status;
}
