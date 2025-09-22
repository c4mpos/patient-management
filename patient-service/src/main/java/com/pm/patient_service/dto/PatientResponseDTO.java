package com.pm.patient_service.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientResponseDTO {
  private String id;

  private String name;

  private String email;

  private String address;

  private LocalDate dateOfBirth;
}
