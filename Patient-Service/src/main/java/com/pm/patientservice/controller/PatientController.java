package com.pm.patientservice.controller;


import com.pm.patientservice.Client.BillingClient;
import com.pm.patientservice.PatientDto.PatientRequestDto;
import com.pm.patientservice.PatientDto.PatientResponseDto;
import com.pm.patientservice.PatientDto.dtoValidation.CreatePatientValidation;
import com.pm.patientservice.service.PatientService;

import io.swagger.v3.oas.annotations .Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import jakarta.validation.groups.Default;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import org.springframework.http.HttpStatus;


@Slf4j
@RestController
@RequestMapping("/patients")
@Tag(name = "Patient Controller", description = "Controller for managing patients")
public class PatientController {

    private PatientService patientService;
    private BillingClient billingClient;


    public PatientController(PatientService patientService, BillingClient billingClient) {
        this.billingClient = billingClient;
        this.patientService = patientService;
    }


    @GetMapping
    @Operation(summary = "Get all patients", description = "Retrieve a list of all patients")
    public ResponseEntity<List<PatientResponseDto>> getPatient() {
        List<PatientResponseDto> patients = patientService.getPatients();
        return ResponseEntity.ok().body(patients);
    }


    @PostMapping("/create")
    @Operation(summary = "Create a new patient", description = "Create a new patient with the provided details")
    public ResponseEntity<PatientResponseDto> createPatient(
            @Validated({Default.class, CreatePatientValidation.class})
            @RequestBody PatientRequestDto patientRequestDto) {

        PatientResponseDto patientResponseDto = patientService.createPatient(patientRequestDto);
        return ResponseEntity.ok().body(patientResponseDto);
    }


    @PutMapping("/{id}")
    @Operation(summary = "Update an existing patient", description = "Update the details of an existing patient by ID")
    public ResponseEntity<PatientResponseDto> updatePatient(@PathVariable UUID Id,
                                                            @Validated({Default.class})
                                                            @RequestBody PatientRequestDto patientRequestDto) {

        PatientResponseDto patientResponseDto = patientService.updatePatient(Id, patientRequestDto);
        return ResponseEntity.ok().body(patientResponseDto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a patient", description = "Delete an existing patient by ID")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id) {

        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/billing-demo/{patientId}")
    @Operation(summary = "Create billing account for a patient", description = "Create a billing account for a patient by ID")
    public ResponseEntity<String> createBillingAccount(@PathVariable(name = "patientId") String patientId, @RequestHeader("Idempotency-key") String requestId) {
        try{
            log.warn("Creating billing account for patientId: {} with requestId: {}", patientId, requestId);
            return ResponseEntity.ok().body(billingClient.createBillingAccount(patientId, requestId));
        } catch (StatusRuntimeException e) {
            if(e.getStatus().getCode()==Status.Code.UNAVAILABLE) {
                return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("Billing service unavailable");
            }
            if(e.getStatus().getCode()==Status.Code.DEADLINE_EXCEEDED) {
                return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT).body("Billing service request timed out");
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating billing account");
        }
    }




}
