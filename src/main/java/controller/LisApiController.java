
package com.lis.lisproject.controller;

import com.lis.lisproject.entity.Patient;
import com.lis.lisproject.repository.PatientRepository;
import com.lis.lisproject.service.LisService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class LisApiController {

    private final PatientRepository patientRepository;
    private final LisService lisService;

    public LisApiController(
            PatientRepository patientRepository,
            LisService lisService) {

        this.patientRepository = patientRepository;
        this.lisService = lisService;
    }

    // Save Patient, Test and Result in patient table
    @PostMapping("/records")
    public ResponseEntity<?> saveRecord(
            @RequestBody SaveRecordRequest request) {

        Patient patient = new Patient();
        patient.setPatientName(request.patientName());
        patient.setAge(request.age());
        patient.setGender(request.gender());

        lisService.saveRecord(
                patient,
                request.testName(),
                request.testStatus(),
                request.resultValue(),
                request.resultStatus()
        );

        return ResponseEntity.ok(
                Map.of("message", "Record saved successfully.")
        );
    }

    // Get all records
    @GetMapping("/patients")
    public List<PatientResponse> getAllPatients() {

        return patientRepository.findAll()
                .stream()
                .map(this::convertPatient)
                .toList();
    }

    // Get record by ID
    @GetMapping("/patients/{id}")
    public ResponseEntity<PatientResponse> getPatientById(
            @PathVariable Long id) {

        return patientRepository.findById(id)
                .map(patient -> ResponseEntity.ok(convertPatient(patient)))
                .orElse(ResponseEntity.notFound().build());
    }

    private PatientResponse convertPatient(Patient patient) {

        return new PatientResponse(
                patient.getPatientId(),
                patient.getPatientName(),
                patient.getAge(),
                patient.getGender(),
                patient.getTestId(),
                patient.getOrderId(),
                patient.getTestName(),
                patient.getTestStatus(),
                patient.getResultValue(),
                patient.getResultStatus()
        );
    }

    public record SaveRecordRequest(
            String patientName,
            Integer age,
            String gender,
            String testName,
            String testStatus,
            String resultValue,
            String resultStatus
    ) {}

    public record PatientResponse(
            Long patientId,
            String patientName,
            Integer age,
            String gender,
            Long testId,
            String orderId,
            String testName,
            String testStatus,
            String resultValue,
            String resultStatus
    ) {}
}
