package com.examly.springapp.service;

import com.examly.springapp.model.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientService {
    Patient addPatient(Patient patient);
    Optional<Patient> getPatientById(Long id);
    List<Patient> getAllPatients();
    Patient updatePatient(Long id, Patient patient);
    void deletePatient(Long id);
}
