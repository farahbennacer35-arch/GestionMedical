package tn.iit.gestiondedoctor.service;

import org.springframework.stereotype.Service;
import tn.iit.gestiondedoctor.entity.Appointment;
import tn.iit.gestiondedoctor.repository.AppointmentRepository;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository repo;

    public AppointmentService(AppointmentRepository repo) {
        this.repo = repo;
    }

    public Appointment create(Appointment appointment) {
        appointment.setId(null); // مهم
        appointment.setStatus("PENDING");
        return repo.save(appointment);
    }

    public List<Appointment> byPatient(Long patientId) {
        return repo.findByPatientId(patientId);
    }

    // ✅ NOUVELLE MÉTHODE UPDATE
    public Appointment update(Long id, Appointment appointment) {
        Appointment existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("RDV introuvable"));

        // Mettre à jour les champs
        existing.setPatientId(appointment.getPatientId());
        existing.setDoctorId(appointment.getDoctorId());
        existing.setDate(appointment.getDate());

        // Garder le status existant si pas fourni
        if (appointment.getStatus() != null) {
            existing.setStatus(appointment.getStatus());
        }

        return repo.save(existing);
    }

    public Appointment confirm(Long id) {
        Appointment a = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("RDV introuvable"));
        a.setStatus("CONFIRMED");
        return repo.save(a);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}