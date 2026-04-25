package tn.iit.gestiondedoctor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.iit.gestiondedoctor.entity.Consultation;
import java.util.List;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {

    // Trouve toutes les consultations pour un appointmentId donné
    List<Consultation> findByAppointmentId(Long appointmentId);

    // Trouve toutes les consultations pour un patientId donné
    // Cette requête fait une jointure avec la table Appointment
    @Query("SELECT c FROM Consultation c WHERE c.appointmentId IN " +
            "(SELECT a.id FROM Appointment a WHERE a.patientId = :patientId)")
    List<Consultation> findByPatientId(@Param("patientId") Long patientId);
}