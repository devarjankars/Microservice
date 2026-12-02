package com.pm.patientservice.service;

import java.time.LocalDate;

import com.pm.patientservice.Exception.EmailAlreadyExistsException;
import com.pm.patientservice.Exception.PatientNotFoundException;
import com.pm.patientservice.Mapper.PatientMapper;
import com.pm.patientservice.PatientDto.PatientRequestDto;
import com.pm.patientservice.PatientDto.PatientResponseDto;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repository.PatientRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PatientService {

    private PatientRepository patientRepository;

    public PatientService( PatientRepository  patientRepository){
        this.patientRepository= patientRepository;
    }

    public List<PatientResponseDto>  getPatients(){
        List<Patient> patients = patientRepository.findAll();
        List<PatientResponseDto>patientResponseDtos=patients.stream().
                map(patient -> PatientMapper.toResponseDto(patient)).toList();
        return patientResponseDtos;
    }

    public  PatientResponseDto createPatient(PatientRequestDto  patientRequestDto){
        if(patientRepository.existsByEmail(patientRequestDto.getEmail())){
            throw new EmailAlreadyExistsException("Email already exists "+patientRequestDto.getEmail());
        }
        Patient patient=  PatientMapper.toModel(patientRequestDto);
        PatientResponseDto  patientResponseDto=  PatientMapper.toResponseDto(patient);
        return patientResponseDto;
    }


    public PatientResponseDto updatePatient( UUID Id, PatientRequestDto patientRequestDto){
        Patient patient= patientRepository.findById(Id).orElseThrow(
                         ()-> new PatientNotFoundException("patient not found"+Id));
        if(patientRepository.existsByEmailAndIdNot(patientRequestDto.getEmail(),Id)){
            throw new EmailAlreadyExistsException("Email already exists "+patientRequestDto.getEmail());
        }
        patient.setName(patientRequestDto.getName());
        patient.setEmail(patientRequestDto.getEmail());
        patient.setAddress(patientRequestDto.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDto.getDateOfBirth()));
    
        Patient updatedPatient = patientRepository.save(patient);
        return  PatientMapper.toResponseDto(updatedPatient);
    }
    
    public void deletePatient(UUID id){
        if(!patientRepository.existsById(id)){
            throw  new PatientNotFoundException("patient not found"+id);
        }
         patientRepository.deleteById(id);
    }









}
