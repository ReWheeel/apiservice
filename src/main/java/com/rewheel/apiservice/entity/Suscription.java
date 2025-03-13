package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity

@Table(name = "suscriptions")
public class Suscription extends BaseEntity {
    private  String plan;
    private String payment;
    private  String description;
    private  String price;
    private  String start_date;
    private  String end_date;

    @OneToMany(mappedBy = "suscription", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<User> users;

    @OneToMany(mappedBy = "suscription", cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Event> events;

}
