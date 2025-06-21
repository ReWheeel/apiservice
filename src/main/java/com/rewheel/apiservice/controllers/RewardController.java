package com.rewheel.apiservice.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.rewheel.apiservice.config.Access;
import org.springframework.security.access.prepost.PreAuthorize;import com.rewheel.apiservice.dto.RewardDTO;
import com.rewheel.apiservice.dto.TransactionDTO;
import com.rewheel.apiservice.service.RewardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static com.rewheel.apiservice.common.ApiConstant.REWARD_BASE_PATH;

@Tag(name = "Rewards", description = "Coupons")
@RestController
@RequiredArgsConstructor
@RequestMapping(REWARD_BASE_PATH)
public class RewardController {
    private final RewardService rewardService;

    @Operation(summary = "Create a coupon")
    @ApiResponse(responseCode = "201", description = "Created")
    @PostMapping
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<RewardDTO> createReward(@RequestBody RewardDTO rewardDTO) {
        RewardDTO createdReward = rewardService.createReward(rewardDTO);
        return new ResponseEntity<>(createdReward, HttpStatus.CREATED);
    }

    @Operation(summary = "Delete a coupon")
    @DeleteMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<String> deleteReward(@PathVariable UUID uuid) {
        String message = rewardService.deleteReward(uuid);
        return ResponseEntity.ok(message);
    }

    @Operation(summary = "Get a coupon")
    @GetMapping("/{uuid}")
    public ResponseEntity<RewardDTO> getRewardByUuid(@PathVariable UUID uuid) {
        RewardDTO reward = rewardService.getRewardByUuid(uuid);
        return ResponseEntity.ok(reward);
    }


    @Operation(summary = "List the coupons that cost this many points")
    @GetMapping("/points")
    public ResponseEntity<List<RewardDTO>> getRewardByPoints(@RequestParam BigDecimal points) {
        List<RewardDTO> rewards = rewardService.getAllRewardsByPoints(points);
        return ResponseEntity.ok(rewards);
    }

    @Operation(summary = "Update a coupon", description = "Fields left out keep their value.")
    @PutMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<RewardDTO> updateReward(@RequestBody RewardDTO rewardDTO, @PathVariable UUID uuid) {
        RewardDTO updatedReward = rewardService.updateReward(rewardDTO, uuid);
        return ResponseEntity.ok(updatedReward);
    }

    @Operation(summary = "Change the price of a coupon")
    @PatchMapping("/{uuid}/points")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<RewardDTO> updateRewardPoints(@PathVariable UUID uuid, @RequestParam BigDecimal points) {
        RewardDTO updatedReward = rewardService.updateRewardPoints(uuid, points);
        return ResponseEntity.ok(updatedReward);
    }

    @Operation(summary = "Activate or deactivate a coupon")
    @PatchMapping("/{uuid}/status")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<RewardDTO> updateRewardStatus(@PathVariable UUID uuid, @RequestParam Boolean status) {
        RewardDTO updatedReward = rewardService.updateRewardStatus(uuid, status);
        return ResponseEntity.ok(updatedReward);
    }

    @Operation(summary = "List active or inactive coupons, 10 per page")
    @GetMapping("/status")
    public ResponseEntity<Page<RewardDTO>> findByStatus(@RequestParam(defaultValue = "true") Boolean status, @RequestParam(defaultValue = "0") int page) {
        Page<RewardDTO> rewards = rewardService.findByStatus(status, page);
        return ResponseEntity.ok(rewards);
    }

    @Operation(summary = "List coupons, 10 per page")
    @GetMapping("/all")
    public ResponseEntity<Page<RewardDTO>> getAllRewards(@RequestParam(defaultValue = "0") int page) {
        Page<RewardDTO> rewards = rewardService.getAllRewards(page);
        return ResponseEntity.ok(rewards);
    }

    @Operation(summary = "List the coupons a user has not redeemed yet")
    @GetMapping("/user/{userUuid}")
    @PreAuthorize(Access.SELF_USER)
    public ResponseEntity<List<RewardDTO>> getFilterTransactionsByUser(@PathVariable UUID userUuid) {
        List<RewardDTO> transactions = rewardService.filterTransactionsByUser(userUuid);
        return ResponseEntity.ok(transactions);
    }

}
