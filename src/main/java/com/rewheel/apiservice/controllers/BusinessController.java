package com.rewheel.apiservice.controllers;

import com.rewheel.apiservice.config.Access;
import org.springframework.security.access.prepost.PreAuthorize;
import com.rewheel.apiservice.dto.BusinessDTO;
import com.rewheel.apiservice.service.BusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

import static com.rewheel.apiservice.common.ApiConstant.BUSINESS_BASE_PATH;

@RestController
@RequiredArgsConstructor
@RequestMapping(BUSINESS_BASE_PATH)
public class BusinessController {

    private final BusinessService businessService;

    @PostMapping
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<BusinessDTO> createBusiness(@RequestBody BusinessDTO businessDTO) {
        BusinessDTO createdBusiness = businessService.createBusiness(businessDTO);
        return ResponseEntity.ok(createdBusiness);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<BusinessDTO> getBusinessByUUID(@PathVariable UUID uuid) {
        BusinessDTO business = businessService.getBusinessByUUID(uuid);
        return ResponseEntity.ok(business);
    }

    @PutMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<BusinessDTO> updateBusiness(@RequestBody BusinessDTO businessDTO, @PathVariable UUID uuid) {
        BusinessDTO updatedBusiness = businessService.updateBusiness(businessDTO, uuid);
        return ResponseEntity.ok(updatedBusiness);
    }

    @PutMapping("/{uuid}/status")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<BusinessDTO> updateBusinessStatus(@PathVariable UUID uuid, @RequestParam Boolean status) {
        BusinessDTO updatedBusiness = businessService.updateBusinessStatus(uuid, status);
        return ResponseEntity.ok(updatedBusiness);
    }

    @DeleteMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<String> deleteBusiness(@PathVariable UUID uuid) {
        String response = businessService.deleteBusiness(uuid);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<BusinessDTO> findByName(@PathVariable String name) {
        BusinessDTO business = businessService.findByName(name);
        return ResponseEntity.ok(business);
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<BusinessDTO> findByPhone(@PathVariable String phone) {
        BusinessDTO business = businessService.findByPhone(phone);
        return ResponseEntity.ok(business);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<BusinessDTO> findByEmail(@PathVariable String email) {
        BusinessDTO business = businessService.findByEmail(email);
        return ResponseEntity.ok(business);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<BusinessDTO>> findByCategory(@PathVariable String category) {
        List<BusinessDTO> business = businessService.findByCategory(category);
        return ResponseEntity.ok(business);
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<BusinessDTO>> findByLocation(@PathVariable String location) {
        List<BusinessDTO> business = businessService.findByLocation(location);
        return ResponseEntity.ok(business);
    }

    @GetMapping("/website/{website}")
    public ResponseEntity<BusinessDTO> findByWebsite(@PathVariable String website) {
        BusinessDTO business = businessService.findByWebsite(website);
        return ResponseEntity.ok(business);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<BusinessDTO>> findByStatus(@PathVariable Boolean status) {
        List<BusinessDTO> business = businessService.findByStatus(status);
        return ResponseEntity.ok(business);
    }

    @GetMapping("/all-status/{status}")
    public ResponseEntity<List<BusinessDTO>> findAllByStatus(@PathVariable Boolean status) {
        List<BusinessDTO> business = businessService.findAllByStatus(status);
        return ResponseEntity.ok(business);
    }

    @GetMapping("/uuid/{uuid}")
    public ResponseEntity<BusinessDTO> findByUuid(@PathVariable UUID uuid) {
        BusinessDTO business = businessService.findByUuid(uuid);
        return ResponseEntity.ok(business);
    }

    @GetMapping("/all")
    public ResponseEntity<Page<BusinessDTO>> getAllBusinesses(@RequestParam(defaultValue = "0") int page) {
        Page<BusinessDTO> businesses = businessService.getAllBusinesses(page);
        return ResponseEntity.ok(businesses);
    }

    @GetMapping("/me/{email}")
    public ResponseEntity<BusinessDTO> getMeByEmail(@PathVariable String email) {
        BusinessDTO business = businessService.getMeByEmail(email);
        return ResponseEntity.ok(business);
    }

    @GetMapping("/search")
    public ResponseEntity<List<BusinessDTO>> searchBusiness(@RequestParam String search) {
        List<BusinessDTO> businesses = businessService.searchBusiness(search);
        return ResponseEntity.ok(businesses);
    }
}
