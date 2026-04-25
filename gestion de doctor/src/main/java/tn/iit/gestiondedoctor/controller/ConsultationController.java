package tn.iit.gestiondedoctor.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import tn.iit.gestiondedoctor.entity.Consultation;
import tn.iit.gestiondedoctor.service.ConsultationService;

@RestController
@RequestMapping("/consultations")
@CrossOrigin("*")
public class ConsultationController {

    private final ConsultationService service;

    public ConsultationController(ConsultationService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public Consultation add(@RequestBody Consultation c) {
        System.out.println("POST /consultations - Creating: " + c.getNotes());
        return service.save(c);
    }

    // GET ALL / BY APPOINTMENT
    @GetMapping
    public List<Consultation> getAll(@RequestParam(required = false) Long appointmentId) {
        if (appointmentId != null) {
            System.out.println("GET /consultations?appointmentId=" + appointmentId);
            return service.byAppointment(appointmentId);
        }
        System.out.println("GET /consultations - Getting all");
        return service.getAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Consultation getById(@PathVariable Long id) {
        System.out.println("GET /consultations/" + id);
        return service.getById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Consultation update(@PathVariable Long id, @RequestBody Consultation c) {
        System.out.println("PUT /consultations/" + id + " - Updating");
        return service.update(id, c);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        System.out.println("DELETE /consultations/" + id);
        service.delete(id);
    }

    // GET BY PATIENT
    @GetMapping("/by-patient")
    public List<Consultation> getByPatient(@RequestParam Long patientId) {
        System.out.println("GET /consultations/by-patient?patientId=" + patientId);
        return service.byPatient(patientId);
    }
}