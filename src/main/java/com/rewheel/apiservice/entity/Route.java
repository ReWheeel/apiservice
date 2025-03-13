package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;

@Getter
@Setter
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

    @ManyToOne
    @JoinColumn(name="user_uuid" , referencedColumnName = "uuid")
    private User user;
}
