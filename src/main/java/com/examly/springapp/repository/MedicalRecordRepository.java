package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

import com.examly.springapp.model.MedicalRecord;
@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord,Long>{
    List<MedicalRecord> findByPatient_Id(Long patientId);
} 