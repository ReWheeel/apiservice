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
        BusinessDTO businessDTO = mapToDTOWithoutRewards(business);
        businessDTO.setRewards(RewardMapper.mapToDTOListWithoutBusiness(business.getRewards()));
        return businessDTO;
    }
    public static BusinessDTO mapToDTOWithoutRewards(Business business) {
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

    public static  Business mapToUpdateEntity(Business business, BusinessDTO businessDTO) {
        business.setName(businessDTO.getName() != null ? businessDTO.getName() : business.getName());
        business.setEmail(businessDTO.getEmail() != null ? businessDTO.getEmail() : business.getEmail());
        business.setCategory(businessDTO.getCategory() != null ? businessDTO.getCategory() : business.getCategory());
        business.setLocation(businessDTO.getLocation() != null ? businessDTO.getLocation() : business.getLocation());
        business.setPhone(businessDTO.getPhone() != null ? businessDTO.getPhone() : business.getPhone());
        business.setWebsite(businessDTO.getWebsite() != null ? businessDTO.getWebsite() : business.getWebsite());
        business.setStatus(businessDTO.getStatus() != null ? businessDTO.getStatus() : business.getStatus());
        return business;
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
