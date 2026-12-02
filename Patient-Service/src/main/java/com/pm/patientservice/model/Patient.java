package com.pm.patientservice.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Patient  extends baseModel {

    @NotNull
    private String name;

    @NotNull
    @Email
    @Column(unique = true)
    private  String email;

    @NotNull
    private String address;

    @NotNull
    private LocalDate  dateOfBirth;

    @NotNull
    private LocalDate  registrationDate;
}
