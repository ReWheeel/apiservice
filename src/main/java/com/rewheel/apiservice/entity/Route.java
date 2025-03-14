package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigInteger;

@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="routes")
public class Route extends BaseEntity {
    private String name;
    private Double distance_kilometers;
    private Double duration_minutes;
    private String start_point;
    private String end_point;
    private BigInteger points;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_uuid" , referencedColumnName = "uuid", nullable = false)
    private User user;
}
