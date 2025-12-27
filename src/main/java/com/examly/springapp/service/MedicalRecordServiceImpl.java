package com.examly.springapp.service;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private com.examly.springapp.repository.PatientRepository patientRepository;

    @Override
    public MedicalRecord addMedicalRecord(MedicalRecord medicalRecord) {
        if (medicalRecord.getPatient() != null && medicalRecord.getPatient().getId() != null) {
             medicalRecord.setPatient(patientRepository.findById(medicalRecord.getPatient().getId()).orElse(null));
        }
        return medicalRecordRepository.save(medicalRecord);
    }

    @Override
    public Optional<MedicalRecord> getMedicalRecordById(Long id) {
        return medicalRecordRepository.findById(id);
    }

    @Override
    public List<MedicalRecord> getAllMedicalRecords() {
        return medicalRecordRepository.findAll();
    }

    @Override
    public MedicalRecord updateMedicalRecord(Long id, MedicalRecord medicalRecord) {
        if (medicalRecordRepository.existsById(id)) {
            medicalRecord.setRecordId(id);
             if (medicalRecord.getPatient() != null && medicalRecord.getPatient().getId() != null) {
                medicalRecord.setPatient(patientRepository.findById(medicalRecord.getPatient().getId()).orElse(null));
            }
            return medicalRecordRepository.save(medicalRecord);
        }
        return null;
    }

    @Override
    public void deleteMedicalRecord(Long id) {
        medicalRecordRepository.deleteById(id);
    }

    @Override
    public List<MedicalRecord> getMedicalRecordsByPatientId(Long patientId) {
        return medicalRecordRepository.findByPatient_Id(patientId);
    }
}
