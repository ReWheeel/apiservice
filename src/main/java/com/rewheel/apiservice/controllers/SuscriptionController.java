package com.rewheel.apiservice.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.config.Access;
import org.springframework.security.access.prepost.PreAuthorize;
import com.rewheel.apiservice.dto.SuscriptionDTO;
import com.rewheel.apiservice.service.SuscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

import static com.rewheel.apiservice.common.ApiConstant.SUSCRIPTION_BASE_PATH;

@Tag(name = "Subscriptions", description = "Plans and their benefits")
@RestController
@RequiredArgsConstructor
@RequestMapping(SUSCRIPTION_BASE_PATH)
public class SuscriptionController {
    private final SuscriptionService suscriptionService;

    @Operation(summary = "List the plans")
    @GetMapping("/all")
    public ResponseEntity<Page<SuscriptionDTO>> getAllSuscriptions(@RequestParam(defaultValue = "0") int page) {
        Page<SuscriptionDTO> suscriptions = suscriptionService.getAllSuscriptions(page);
        return ResponseEntity.ok(suscriptions);
    }


    @Operation(summary = "Get a plan")
    @GetMapping("/{uuid}")
    public ResponseEntity<SuscriptionDTO> getSuscriptionByUUID(@PathVariable UUID uuid) {
        SuscriptionDTO suscription = suscriptionService.getSuscriptionByUUID(uuid);
        return ResponseEntity.ok(suscription);
    }

    @Operation(summary = "Create a plan")
    @ApiResponse(responseCode = "201", description = "Created")
    @PostMapping
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<SuscriptionDTO> createSuscription(@Valid @RequestBody SuscriptionDTO suscriptionDTO) {
        SuscriptionDTO createdSuscription = suscriptionService.createSuscription(suscriptionDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdSuscription);
    }

    @Operation(summary = "Update a plan", description = "Fields left out keep their value.")
    @PutMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<SuscriptionDTO> updateSuscription(@RequestBody SuscriptionDTO suscriptionDTO, @PathVariable UUID uuid) {
        SuscriptionDTO updatedSuscription = suscriptionService.updateSuscription(suscriptionDTO, uuid);
        return ResponseEntity.ok(updatedSuscription);
    }

    @Operation(summary = "Delete a plan and its events")
    @DeleteMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<String> deleteSuscription(@PathVariable UUID uuid) {
        String message = suscriptionService.deleteSuscription(uuid);
        return ResponseEntity.ok(message);
    }

    // Demo only: the plan changes right away, no payment is taken
    @Operation(summary = "Change your plan", description = "No payment is taken.")
    @PostMapping("/{uuid}/subscribe")
    public ResponseEntity<SuscriptionDTO> subscribe(@PathVariable UUID uuid, @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(suscriptionService.subscribe(user.getUuid(), uuid));
    }
}
