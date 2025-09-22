package com.pm.patient_service.mapper;

import java.time.LocalDate;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.model.Patient;

public class PatientMapper {
  public static PatientResponseDTO toDTO(Patient patient) {
    return PatientResponseDTO.builder()
        .id(patient.getId().toString())
        .name(patient.getName())
        .email(patient.getEmail())
        .address(patient.getAddress())
        .dateOfBirth(patient.getDateOfBirth())
        .build();
  }

  public static Patient toModel(PatientRequestDTO request) {
    return Patient.builder()
        .name(request.getName())
        .email(request.getEmail())
        .address(request.getAddress())
        .dateOfBirth(LocalDate.parse(request.getDateOfBirth()))
        .registeredDate(LocalDate.parse(request.getRegisteredDate()))
        .build();
  }

  public static Patient toModel(PatientResponseDTO response) {
    return Patient.builder()
        .name(response.getName())
        .email(response.getEmail())
        .address(response.getAddress())
        .dateOfBirth(response.getDateOfBirth())
        .build();
  }
}
