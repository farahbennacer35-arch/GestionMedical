package tn.iit.gestiondedoctor.controller;

import org.springframework.web.bind.annotation.*;
import tn.iit.gestiondedoctor.entity.Appointment;
import tn.iit.gestiondedoctor.service.AppointmentService;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public Appointment create(@RequestBody Appointment appointment) {
        return service.create(appointment);
    }

    // GET BY PATIENT
    @GetMapping
    public List<Appointment> byPatient(@RequestParam Long patientId) {
        return service.byPatient(patientId);
    }

    // UPDATE - ✅ NOUVELLE MÉTHODE
    @PutMapping("/{id}")
    public Appointment update(@PathVariable Long id, @RequestBody Appointment appointment) {
        return service.update(id, appointment);
    }

    // CONFIRM
    @PutMapping("/{id}/confirm")
    public Appointment confirm(@PathVariable Long id) {
        return service.confirm(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}