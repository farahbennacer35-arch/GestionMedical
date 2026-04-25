package tn.iit.gestiondedoctor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.gestiondedoctor.entity.Appointment;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientId(Long patientId);
}
