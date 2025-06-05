package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.BusinessDTO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BusinessService {
    //* For users, admin and moderator
    //* CRUD
    BusinessDTO createBusiness(BusinessDTO businessDTO);
    BusinessDTO getBusinessByUUID(UUID uuid);
    BusinessDTO updateBusiness(BusinessDTO businessDTO, UUID uuid);
    BusinessDTO updateBusinessStatus(UUID uuid, Boolean status);
    String deleteBusiness(UUID uuid);


    BusinessDTO findByName(String name);
    BusinessDTO findByPhone(String phone);
    BusinessDTO findByEmail(String email);
    List<BusinessDTO> findByCategory(String category);
    List<BusinessDTO> findByLocation(String location);
    BusinessDTO findByWebsite(String website);
    List<BusinessDTO> findByStatus(Boolean status);
    List<BusinessDTO> findAllByStatus(Boolean status);
    BusinessDTO findByUuid(UUID uuid);

    //* For users
    Page<BusinessDTO> getAllBusinesses(int page);
    BusinessDTO getMeByEmail(String email);


    List<BusinessDTO> searchBusiness(String search);
}
