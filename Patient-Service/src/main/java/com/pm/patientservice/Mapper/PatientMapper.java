package com.pm.patientservice.Mapper;

import com.pm.patientservice.PatientDto.PatientRequestDto;
import com.pm.patientservice.PatientDto.PatientResponseDto;
import com.pm.patientservice.model.Patient;

import java.time.LocalDate;

public class PatientMapper {

   public static PatientResponseDto toResponseDto(Patient patient){
       PatientResponseDto responseDto= new PatientResponseDto();
       responseDto.setId(patient.getName());
       responseDto.setEmail(patient.getEmail());
       responseDto.setName(patient.getName());
       responseDto.setDateOfBirth(patient.getDateOfBirth().toString());
       return responseDto;
  }
  public static Patient toModel( PatientRequestDto patientRequestDto){
       Patient patient= new Patient();
       patient.setAddress(patientRequestDto.getAddress());
       patient.setName(patientRequestDto.getName());
       patient.setEmail(patientRequestDto.getEmail());
       patient.setDateOfBirth(LocalDate.parse(patientRequestDto.getDateOfBirth()));
       patient.setRegistrationDate(LocalDate.parse(patientRequestDto.getRegisterDate()));
       return patient;

  }

}
