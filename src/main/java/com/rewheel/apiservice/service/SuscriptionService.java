package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.SuscriptionDTO;

import java.util.UUID;

public interface SuscriptionService {
    SuscriptionDTO getSuscriptionByUUID(UUID uuid);
    SuscriptionDTO updateSuscription(SuscriptionDTO suscriptionDTO, UUID uuid);
    String deleteSuscription(UUID uuid);
}
