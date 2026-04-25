package tn.iit.gestiondedoctor.service;

import org.springframework.stereotype.Service;
import tn.iit.gestiondedoctor.entity.Consultation;
import tn.iit.gestiondedoctor.repository.ConsultationRepository;
import java.util.List;

@Service
public class ConsultationService {

    private final ConsultationRepository repository;

    public ConsultationService(ConsultationRepository repository) {
        this.repository = repository;
    }

    public Consultation save(Consultation c) {
        return repository.save(c);
    }

    public List<Consultation> getAll() {
        return repository.findAll();
    }

    public Consultation getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultation introuvable avec ID: " + id));
    }

    public Consultation update(Long id, Consultation c) {
        Consultation existing = getById(id);
        existing.setAppointmentId(c.getAppointmentId());
        existing.setNotes(c.getNotes());
        existing.setPrescription(c.getPrescription());
        return repository.save(existing);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Consultation introuvable avec ID: " + id);
        }
        repository.deleteById(id);
    }

    public List<Consultation> byAppointment(Long appointmentId) {
        return repository.findByAppointmentId(appointmentId);
    }

    public List<Consultation> byPatient(Long patientId) {
        return repository.findByPatientId(patientId);
    }
}