package tn.iit.gestiondepatient.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.gestiondepatient.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
