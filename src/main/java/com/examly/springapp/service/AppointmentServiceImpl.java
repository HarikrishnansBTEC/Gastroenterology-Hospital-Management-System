package com.examly.springapp.service;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private com.examly.springapp.repository.PatientRepository patientRepository;

    @Autowired
    private com.examly.springapp.repository.DoctorRepository doctorRepository;

    @Override
    public Appointment addAppointment(Appointment appointment) {
        if (appointment.getPatient() != null && appointment.getPatient().getId() != null) {
            appointment.setPatient(patientRepository.findById(appointment.getPatient().getId()).orElse(null));
        }
        if (appointment.getDoctor() != null && appointment.getDoctor().getDoctorId() != null) {
            appointment.setDoctor(doctorRepository.findById(appointment.getDoctor().getDoctorId()).orElse(null));
        }
        return appointmentRepository.save(appointment);
    }

    @Override
    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @Override
    public Appointment updateAppointment(Long id, Appointment appointment) {
        if (appointmentRepository.existsById(id)) {
            appointment.setAppointmentId(id);
             if (appointment.getPatient() != null && appointment.getPatient().getId() != null) {
                appointment.setPatient(patientRepository.findById(appointment.getPatient().getId()).orElse(null));
            }
            if (appointment.getDoctor() != null && appointment.getDoctor().getDoctorId() != null) {
                appointment.setDoctor(doctorRepository.findById(appointment.getDoctor().getDoctorId()).orElse(null));
            }
            return appointmentRepository.save(appointment);
        }
        return null;
    }

    @Override
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

    @Override
    public List<Appointment> getAppointmentsByStatus(String status) {
        return appointmentRepository.findByStatus(status);
    }
}
