package org.example.session10.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.session10.dto.request.PatientCreateRequestDto;
import org.example.session10.dto.request.PrescriptionDto;
import org.example.session10.dto.request.PrescriptionRequestDto;
import org.example.session10.dto.response.ApiResponse;
import org.example.session10.dto.response.PatientDto;
import org.example.session10.service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/patients")
@Slf4j
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PatientDto>> addPatient(@RequestBody PatientCreateRequestDto request) {
        log.info("Nhan yeu cau them benh nhan: {}", request.getFullName());
        if (request.getAge() != null && request.getAge() > 120) {
            log.warn("Tuoi benh nhan bat thuong cao: {} - {}", request.getAge(), request.getFullName());
        }
        PatientDto dto = patientService.addPatient(request);
        ApiResponse<PatientDto> response = ApiResponse.success(dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/test-error")
    public ResponseEntity<ApiResponse<Integer>> testError() {
        int result = 10 / 0;
        ApiResponse<Integer> response = ApiResponse.success(result);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{patientId}/prescriptions/{prescriptionId}")
    public ResponseEntity<ApiResponse<PrescriptionDto>> getPrescriptionForPatient(@PathVariable Long patientId,
            @PathVariable Long prescriptionId) {
        PrescriptionDto dto = patientService.getPrescriptionForPatient(patientId, prescriptionId);
        ApiResponse<PrescriptionDto> response = ApiResponse.success(dto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{patientId}/prescriptions")
    public ResponseEntity<ApiResponse<PrescriptionDto>> addPrescriptionForPatient(@PathVariable Long patientId,
            @RequestBody PrescriptionRequestDto request) {
        PrescriptionDto dto = patientService.addPrescriptionForPatient(patientId, request);
        ApiResponse<PrescriptionDto> response = ApiResponse.success(dto);
        return ResponseEntity.ok(response);
    }
}
