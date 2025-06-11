package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import com.rewheel.apiservice.enums.PaymentMethod;
import com.rewheel.apiservice.enums.TypePlan;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.Date;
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

    private String name;
    private String period;
    private List<String> benefits;
    private  String description;


    @Enumerated(EnumType.STRING)
    private PaymentMethod payment;

    private  String price;
    private Date start_date;
    private Date end_date;

//    @OneToOne(mappedBy = "suscription", cascade = CascadeType.ALL, orphanRemoval = true)
//    private User user;

    @OneToMany(mappedBy = "suscription", cascade = CascadeType.ALL , orphanRemoval = true, fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Event> events;


    @PrePersist
    @PreUpdate
    private void updateDescription() {
        if (this.plan != null) {
            this.description = this.plan.getDescription();
        }
    }

    public void setPlan(TypePlan plan) {
        this.plan = plan;
        if (plan != null) {
            this.description = plan.getDescription();
        }
    }


}
