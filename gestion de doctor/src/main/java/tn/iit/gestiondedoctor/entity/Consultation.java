package tn.iit.gestiondedoctor.entity;

import jakarta.persistence.*;

@Entity
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long appointmentId;

    @Column(length = 2000)
    private String notes;

    @Column(length = 2000)
    private String prescription;

    public Long getId() { return id; }
    public Long getAppointmentId() { return appointmentId; }
    public String getNotes() { return notes; }
    public String getPrescription() { return prescription; }

    public void setId(Long id) { this.id = id; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setPrescription(String prescription) { this.prescription = prescription; }
}
