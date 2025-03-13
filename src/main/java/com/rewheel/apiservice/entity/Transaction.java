package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;
import java.util.UUID;
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "transactions")
public class Transactions extends BaseEntity {
    @Column(unique = true, nullable = false)
    private UUID user_uuid;
    private UUID reward_uuid;
    private String description;
    private BigInteger points;

    @ManyToOne
    @JoinColumn(name = "user_uuid", referencedColumnName = "uuid", insertable = false, updatable = false)
    private User user;


}
