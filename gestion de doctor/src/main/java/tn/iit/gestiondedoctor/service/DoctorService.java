package tn.iit.gestiondedoctor.service;

import org.springframework.stereotype.Service;
import tn.iit.gestiondedoctor.entity.Doctor;
import tn.iit.gestiondedoctor.repository.DoctorRepository;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository repo;

    public DoctorService(DoctorRepository repo) {
        this.repo = repo;
    }

    public List<Doctor> all() {
        return repo.findAll();
    }

    public Doctor save(Doctor d) {
        return repo.save(d);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Doctor get(Long id) {
        return repo.findById(id).orElse(null);
    }
}
