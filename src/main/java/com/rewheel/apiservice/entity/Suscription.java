package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import com.rewheel.apiservice.enums.PaymentMethod;
import com.rewheel.apiservice.enums.TypePlan;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "suscriptions")
public class Suscription extends BaseEntity {

    @Enumerated(EnumType.STRING)
    private TypePlan plan = TypePlan.BASIC;

    @Enumerated(EnumType.STRING)
    private PaymentMethod payment;

    private  String description;
    private  String price;
    private  String start_date;
    private  String end_date;

    @OneToMany(mappedBy = "suscription", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<User> users;

    @OneToMany(mappedBy = "suscription", cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Event> events;
}
