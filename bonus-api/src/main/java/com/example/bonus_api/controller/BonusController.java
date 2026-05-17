package com.example.bonus_api.controller;

import com.example.bonus_api.dto.KpiSubmissionRequest;
import com.example.bonus_api.model.BonusRecord;
import com.example.bonus_api.service.BonusCalculationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/performances")
public class BonusController {

    private final BonusCalculationService bonusService;

    public BonusController(BonusCalculationService bonusService) {
        this.bonusService = bonusService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<BonusRecord> calculateBonus(@Valid @RequestBody KpiSubmissionRequest request) {
        BonusRecord result = bonusService.processBonus(request);
        return ResponseEntity.ok(result);
    }
}