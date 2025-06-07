package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.SuscriptionDTO;
import com.rewheel.apiservice.entity.Suscription;
import com.rewheel.apiservice.enums.PaymentMethod;
import com.rewheel.apiservice.enums.TypePlan;
import com.rewheel.apiservice.exception.InvalidEnums;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access =  AccessLevel.PRIVATE)
public class SuscriptionMapper {

    public static Suscription mapToEntity(SuscriptionDTO suscriptionDTO) {
        return Suscription.builder()
                .uuid(suscriptionDTO.getUuid())
                .plan(getPlan(suscriptionDTO.getPlan().name()))
                .payment(getPayment(suscriptionDTO.getPayment().name()))
                .name(suscriptionDTO.getName())
                .period(suscriptionDTO.getPeriod())
                .benefits(suscriptionDTO.getBenefits() != null ? suscriptionDTO.getBenefits() : List.of())
                .description(suscriptionDTO.getDescription())
                .price(suscriptionDTO.getPrice())
                .start_date(suscriptionDTO.getStart_date())
                .end_date(suscriptionDTO.getEnd_date())
                .build();
    }

    public static SuscriptionDTO mapToDTO(Suscription suscription) {
        return SuscriptionDTO.builder()
                .uuid(suscription.getUuid())
                .plan(suscription.getPlan())
                .payment(suscription.getPayment())
                .name(suscription.getName())
                .period(suscription.getPeriod())
                .benefits(suscription.getBenefits())
                .description(suscription.getDescription())
                .price(suscription.getPrice())
                .start_date(suscription.getStart_date())
                .end_date(suscription.getEnd_date())
                .build();
    }

    public static Suscription mapToUpdateEntity(Suscription suscription, SuscriptionDTO suscriptionDTO) {
        suscription.setPlan(suscriptionDTO.getPlan() != null ? getPlan(suscriptionDTO.getPlan().name()) : suscription.getPlan());
        suscription.setPayment(suscriptionDTO.getPayment() != null ? getPayment(suscriptionDTO.getPayment().name()) : suscription.getPayment());
        suscription.setDescription(suscriptionDTO.getDescription() != null ? suscriptionDTO.getDescription() : suscription.getDescription());
        suscription.setName(suscriptionDTO.getName() != null ? suscriptionDTO.getName() : suscription.getName());
        suscription.setPeriod(suscriptionDTO.getPeriod() != null ? suscriptionDTO.getPeriod() : suscription.getPeriod());
        suscription.setBenefits(suscriptionDTO.getBenefits() != null ? suscriptionDTO.getBenefits() : suscription.getBenefits());
        suscription.setPrice(suscriptionDTO.getPrice() != null ? suscriptionDTO.getPrice() : suscription.getPrice());
        return suscription;
    }
    public static List<SuscriptionDTO> mapToDTOList(List<Suscription> suscriptions) {
        return suscriptions.stream()
                .map(SuscriptionMapper::mapToDTO)
                .collect(java.util.stream.Collectors.toList());
    }

    public static List<Suscription> mapToEntityList(List<SuscriptionDTO> suscriptionDTOs) {
        return suscriptionDTOs.stream()
                .map(SuscriptionMapper::mapToEntity)
                .collect(java.util.stream.Collectors.toList());
    }


    public static PaymentMethod getPayment(String  paymentMethod) {
        try{
            return PaymentMethod.valueOf(paymentMethod.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidEnums("Invalid payment method: " + paymentMethod);
        }
    }
    public static TypePlan getPlan(String plan) {
        try {
            return TypePlan.valueOf(plan.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidEnums("Invalid plan: " + plan);
        }
    }
}
