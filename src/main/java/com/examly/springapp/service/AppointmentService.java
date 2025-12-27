package com.examly.springapp.service;

import com.examly.springapp.model.Appointment;

import java.util.List;
import java.util.Optional;

public interface AppointmentService {
    Appointment addAppointment(Appointment appointment);
    Optional<Appointment> getAppointmentById(Long id);
    List<Appointment> getAllAppointments();
    Appointment updateAppointment(Long id, Appointment appointment);
    void deleteAppointment(Long id);
    List<Appointment> getAppointmentsByStatus(String status);
}
