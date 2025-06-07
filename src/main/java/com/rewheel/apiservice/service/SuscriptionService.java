package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.SuscriptionDTO;
import com.rewheel.apiservice.entity.Suscription;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface SuscriptionService {
    Page<SuscriptionDTO> getAllSuscriptions(int page);
    SuscriptionDTO createSuscription(SuscriptionDTO suscriptionDTO);
    SuscriptionDTO getSuscriptionByUUID(UUID uuid);
    SuscriptionDTO updateSuscription(SuscriptionDTO suscriptionDTO, UUID uuid);
    String deleteSuscription(UUID uuid);
    SuscriptionDTO subscribe(UUID userUuid, UUID suscriptionUuid);
}
