package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigInteger;
import java.util.List;

@Entity
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = "business")
@Table(name = "rewards")
public class Reward extends BaseEntity {
    private String title;
    private String description;
    private Boolean status;
    private BigInteger points;
    private String image_url;

    @OneToMany(mappedBy = "reward", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Transaction> transactions;

    @ManyToOne
    @JoinColumn(name = "business_uuid", referencedColumnName = "uuid")
    private Business business;

}
