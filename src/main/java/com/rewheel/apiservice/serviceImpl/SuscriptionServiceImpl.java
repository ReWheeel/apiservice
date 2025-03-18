package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.SuscriptionDTO;
import com.rewheel.apiservice.entity.Suscription;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.SuscriptionMapper;
import com.rewheel.apiservice.repository.SuscriptionRepository;
import com.rewheel.apiservice.service.SuscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SuscriptionServiceImpl implements SuscriptionService {
    SuscriptionRepository suscriptionRepository;

    @Override
    public SuscriptionDTO getSuscriptionByUUID(UUID uuid) {
        Suscription suscription = suscriptionRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Suscription not found with UUID: " + uuid)
        );
        return SuscriptionMapper.mapToDTO(suscription);
    }

    @Override
    public SuscriptionDTO updateSuscription(SuscriptionDTO suscriptionDTO, UUID uuid) {
        Suscription suscription = suscriptionRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Suscription not found with UUID: " + uuid)
        );
        suscription = SuscriptionMapper.mapToEntity(suscriptionDTO);
        Suscription savedSuscription = suscriptionRepository.save(suscription);
        return SuscriptionMapper.mapToDTO(savedSuscription);
    }

    @Override
    public String deleteSuscription(UUID uuid) {
        Suscription suscription = suscriptionRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Suscription not found with UUID: " + uuid)
        );
        suscriptionRepository.delete(suscription);
        return "Suscription with UUID " + uuid + " has been deleted successfully";
    }


}
