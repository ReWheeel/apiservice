package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.BusinessDTO;
import com.rewheel.apiservice.entity.Business;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.BusinessMapper;
import com.rewheel.apiservice.repository.BusinessRepository;
import com.rewheel.apiservice.service.BusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BusinessServiceImpl implements BusinessService {
    private final BusinessRepository businessRepository;

    @Override
    public BusinessDTO createBusiness(BusinessDTO businessDTO) {
        Business business = BusinessMapper.mapToEntity(businessDTO);
        Business savedBusiness = businessRepository.save(business);
        return BusinessMapper.mapToDTO(savedBusiness);
    }

    @Override
    public BusinessDTO getBusinessByUUID(UUID uuid) {
        Business business = businessRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Business not found with UUID: " + uuid)
        );
        return BusinessMapper.mapToDTO(business);
    }

    @Override
    public BusinessDTO updateBusiness(BusinessDTO businessDTO, UUID uuid) {
        Business business =businessRepository.findByUuid(uuid).
                orElseThrow(
                        () -> new ResourceNotFound("Business not found with UUID: " + uuid)
                );
        business = BusinessMapper.mapToEntity(businessDTO);
        Business savedBusiness = businessRepository.save(business);
        return BusinessMapper.mapToDTO(savedBusiness);
    }

    @Override
    public BusinessDTO updateBusinessStatus(UUID uuid, Boolean status) {
        Business business = businessRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Business not found with UUID: " + uuid)
        );
        business.setStatus(status);
        Business savedBusiness = businessRepository.save(business);
        return BusinessMapper.mapToDTO(savedBusiness);
    }

    @Override
    public String deleteBusiness(UUID uuid) {
        Business business = businessRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Business not found with UUID: " + uuid)
        );
        businessRepository.delete(business);
        return "Business with this uuid " + uuid + "business: "+ business + " has been deleted successfully";
    }

    @Override
    public BusinessDTO findByName(String name) {
        Business business = businessRepository.findByName(name).orElseThrow(
                () -> new ResourceNotFound("Business not found with name: " + name)
        );
        return BusinessMapper.mapToDTO(business);
    }

    @Override
    public BusinessDTO findByPhone(String phone) {
        Business business = businessRepository.findByPhone(phone).orElseThrow(
                () -> new ResourceNotFound("Business not found with phone: " + phone)
        );
        return BusinessMapper.mapToDTO(business);
    }

    @Override
    public BusinessDTO findByEmail(String email) {
        Business business = businessRepository.findByEmail(email).orElseThrow(
                () -> new ResourceNotFound("Business not found with email: " + email)
        );
        return BusinessMapper.mapToDTO(business);
    }

    @Override
    public BusinessDTO findByCategory(String category) {
        Business business = businessRepository.findByCategory(category).orElseThrow(
                () -> new ResourceNotFound("Business not found with category: " + category)
        );
        return BusinessMapper.mapToDTO(business);
    }

    @Override
    public BusinessDTO findByLocation(String location) {
        Business business = businessRepository.findByLocation(location).orElseThrow(
                () -> new ResourceNotFound("Business not found with location: " + location)
        );
        return BusinessMapper.mapToDTO(business);
    }

    @Override
    public BusinessDTO findByWebsite(String website) {
        Business business = businessRepository.findByWebsite(website).orElseThrow(
                () -> new ResourceNotFound("Business not found with website: " + website)
        );
        return BusinessMapper.mapToDTO(business);
    }

    @Override
    public BusinessDTO findByStatus(Boolean status) {
        Business business = businessRepository.findByStatus(status).orElseThrow(
                () -> new ResourceNotFound("Business not found with status: " + status)
        );
        return BusinessMapper.mapToDTO(business);
    }

    @Override
    public BusinessDTO findAllByStatus(Boolean status) {
        Business business = businessRepository.findAllByStatus(status).orElseThrow(
                () -> new ResourceNotFound("Business not found with status: " + status)
        );
        return BusinessMapper.mapToDTO(business);
    }

    @Override
    public BusinessDTO findByUuid(UUID uuid) {
        Business business = businessRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Business not found with UUID: " + uuid)
        );
        return BusinessMapper.mapToDTO(business);
    }

    @Override
    public Page<BusinessDTO> getAllBusinesses(int page) {
        Page<Business> businesses = businessRepository.findAll(PageRequest.of(page, 10));
        return businesses.map(BusinessMapper::mapToDTO);
    }

    @Override
    public BusinessDTO getMeByEmail(String email) {
        Business business = businessRepository.findByEmail(email).orElseThrow(
                () -> new ResourceNotFound("Business not found with email: " + email)
        );
        return BusinessMapper.mapToDTO(business);
    }

    @Override
    public List<BusinessDTO> searchBusiness(String search) {
        List<Business> businesses = businessRepository.search(search).orElseThrow(
                () -> new ResourceNotFound("Business not found with search: " + search)
        );
        return BusinessMapper.mapToDTOList(businesses);
    }
}
