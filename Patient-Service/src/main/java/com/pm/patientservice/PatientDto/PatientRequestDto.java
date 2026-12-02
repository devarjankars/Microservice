package com.pm.patientservice.PatientDto;

import com.pm.patientservice.PatientDto.dtoValidation.CreatePatientValidation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;



public class PatientRequestDto {

    @NotBlank
    @Size(max = 100, message = "Name cannot exceed 100 character ")
    private String name;

    @NotBlank
    @Email(message = " Email required")
    private   String email;

    @NotBlank(message = "Address required")
    private  String address;


    @NotBlank( groups = CreatePatientValidation.class , message = "Date of birth Required")
    private String  dateOfBirth;


    @NotNull(message = "Register date  is Required")
    private  String registerDate;


    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getRegisterDate() {
        return registerDate;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }




}
