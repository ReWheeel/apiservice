package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.BusinessDTO;
import com.rewheel.apiservice.entity.Business;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)

public class BusinessMapper {
    public static BusinessDTO mapToDTO(Business business) {
        return BusinessDTO.builder()
                .uuid(business.getUuid())
                .name(business.getName())
                .email(business.getEmail())
                .category(business.getCategory())
                .location(business.getLocation())
                .phone(business.getPhone())
                .website(business.getWebsite())
                .status(business.getStatus())
                .build();
    }
    public static Business mapToEntity(BusinessDTO businessDTO) {
        return Business.builder()
                .uuid(businessDTO.getUuid())
                .name(businessDTO.getName())
                .email(businessDTO.getEmail())
                .category(businessDTO.getCategory())
                .location(businessDTO.getLocation())
                .phone(businessDTO.getPhone())
                .website(businessDTO.getWebsite())
                .status(businessDTO.getStatus())
                .build();
    }

    public static List<BusinessDTO> mapToDTOList(List<Business> businesses) {
        return businesses.stream()
                .map(BusinessMapper::mapToDTO)
                .collect(Collectors.toList());
    }
    public static List<Business> mapToEntityList(List<BusinessDTO> businessDTOs) {
        return businessDTOs.stream()
                .map(BusinessMapper::mapToEntity)
                .collect(Collectors.toList());
    }

    public static Page<BusinessDTO> mapToRouteDTOPage(Page<Business> businesses) {
        return businesses.map(BusinessMapper::mapToDTO);
    }
}
