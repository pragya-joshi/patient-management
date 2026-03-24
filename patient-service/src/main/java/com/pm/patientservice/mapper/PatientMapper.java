package com.pm.patientservice.mapper;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.model.Patient;

import java.time.LocalDate;

public class PatientMapper {

    public static PatientResponseDTO toDTO(Patient patient){
        PatientResponseDTO patientDTO = new PatientResponseDTO();
        patientDTO.setId(patient.getId());
        patientDTO.setName(patient.getName());
        patientDTO.setAddress(patient.getAddress());
        patientDTO.setEmail(patient.getEmail());
        patientDTO.setDateOfBirth(patient.getDateOfBirth().toString());

        return patientDTO;
    }


    public static Patient toModel(PatientRequestDTO patientRequestDTO){
        Patient patientDTO = new Patient();
        patientDTO.setName(patientRequestDTO.getName());
        patientDTO.setAddress(patientRequestDTO.getAddress());
        patientDTO.setEmail(patientRequestDTO.getEmail());
        patientDTO.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        patientDTO.setRegisteredDate(LocalDate.parse(patientRequestDTO.getRegisteredDate()));

        return patientDTO;
    }
}
