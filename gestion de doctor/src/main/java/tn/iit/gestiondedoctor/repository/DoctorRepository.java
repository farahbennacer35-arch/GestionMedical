package tn.iit.gestiondedoctor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.gestiondedoctor.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
