package com.rewheel.apiservice.serviceImpl;

import org.springframework.transaction.annotation.Transactional;
import com.rewheel.apiservice.repository.UserRepository;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.dto.SuscriptionDTO;
import com.rewheel.apiservice.entity.Suscription;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.SuscriptionMapper;
import com.rewheel.apiservice.repository.SuscriptionRepository;
import com.rewheel.apiservice.service.SuscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SuscriptionServiceImpl implements SuscriptionService {
    private final UserRepository userRepository;
    private final SuscriptionRepository suscriptionRepository;

    public Page<SuscriptionDTO> getAllSuscriptions(int page) {
        int size = 10;
        Page<Suscription> suscriptions = suscriptionRepository.findAll(PageRequest.of(page, size));
        return suscriptions.map(SuscriptionMapper::mapToDTO);
    }

    @Override
    public SuscriptionDTO createSuscription(SuscriptionDTO suscriptionDTO) {
        Suscription suscription = SuscriptionMapper.mapToEntity(suscriptionDTO);
        suscriptionRepository.save(suscription);
        return SuscriptionMapper.mapToDTO(suscription);
    }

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
        suscription = SuscriptionMapper.mapToUpdateEntity(suscription, suscriptionDTO);
        suscriptionRepository.save(suscription);
        return SuscriptionMapper.mapToDTO(suscription);
    }

    @Override
    public String deleteSuscription(UUID uuid) {
        Suscription suscription = suscriptionRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Suscription not found with UUID: " + uuid)
        );
        suscriptionRepository.delete(suscription);
        return "Suscription with UUID " + uuid + " has been deleted successfully";
    }

    @Override
    @Transactional
    public SuscriptionDTO subscribe(UUID userUuid, UUID suscriptionUuid) {
        Suscription suscription = suscriptionRepository.findByUuid(suscriptionUuid).orElseThrow(
                () -> new ResourceNotFound("Suscription not found with UUID: " + suscriptionUuid)
        );
        User user = userRepository.findByUuid(userUuid).orElseThrow(
                () -> new ResourceNotFound("User not found with UUID: " + userUuid)
        );
        user.setSuscription(suscription);
        return SuscriptionMapper.mapToDTO(suscription);
    }
}
