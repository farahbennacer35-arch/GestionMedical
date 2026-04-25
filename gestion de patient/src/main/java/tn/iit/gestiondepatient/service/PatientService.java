package tn.iit.gestiondepatient.service;

import org.springframework.stereotype.Service;
import tn.iit.gestiondepatient.entity.Patient;
import tn.iit.gestiondepatient.repository.PatientRepository;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public List<Patient> findAll() {
        return repository.findAll();
    }

    public Patient save(Patient patient) {
        return repository.save(patient);
    }

    public Patient findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
