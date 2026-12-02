package com.pm.patientservice.PatientDto;
//DTO class




public class PatientResponseDto {
    private String Id;
    private String name;
    private String email;

    private String  dateOfBirth;

    public String getId() {
        return Id;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }



    public void setEmail(String email) {
        this.email = email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        Id = id;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }




}
