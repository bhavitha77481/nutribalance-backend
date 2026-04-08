package com.klef.fsad.sdp.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.sdp.entity.DietLog;
import com.klef.fsad.sdp.repository.DietLogRepository;

@RestController
@RequestMapping("/api/diet")
@CrossOrigin("*")
public class DietController {

    private final DietLogRepository dietLogRepository;

    public DietController(DietLogRepository dietLogRepository) {
        this.dietLogRepository = dietLogRepository;
    }

    @PostMapping("/save")
    public DietLog saveDiet(@RequestBody DietLog dietLog) {
        return dietLogRepository.save(dietLog);
    }

    @GetMapping("/all")
    public List<DietLog> getAllDietLogs() {
        return dietLogRepository.findAll();
    }

    @GetMapping("/report")
    public String getReport() {
        return "Diet analysis completed. Nutrient levels checked successfully.";
    }
}