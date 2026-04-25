package tn.iit.gestiondepatient.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import tn.iit.gestiondepatient.entity.Patient;
import tn.iit.gestiondepatient.repository.PatientRepository;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientRepository patientRepository;

    public PatientController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // REST API
    @GetMapping
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return patientRepository.save(patient);
    }

    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
        patient.setId(id);
        return patientRepository.save(patient);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id) {
        patientRepository.deleteById(id);
    }
}

// Controller pour le front (Thymeleaf)
@Controller
class PatientViewController {

    private final PatientRepository patientRepository;

    public PatientViewController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // Afficher la liste des patients
    @GetMapping("/patients-view")
    public String getPatients(Model model) {
        List<Patient> patients = patientRepository.findAll();
        model.addAttribute("patients", patients);
        return "patients";
    }

    // Afficher le formulaire d'ajout
    @GetMapping("/patients-view/new")
    public String showAddForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "patient-form";
    }

    // Enregistrer un nouveau patient
    @PostMapping("/patients-view/save")
    public String savePatient(@ModelAttribute Patient patient) {
        System.out.println("=== SAVING PATIENT ===");
        System.out.println("Nom: " + patient.getNom());
        System.out.println("Prenom: " + patient.getPrenom());
        System.out.println("Age: " + patient.getAge());

        Patient saved = patientRepository.save(patient);
        System.out.println("Patient saved with ID: " + saved.getId());

        return "redirect:/patients-view";
    }

    // Afficher le formulaire de modification
    @GetMapping("/patients-view/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid patient Id:" + id));
        model.addAttribute("patient", patient);
        return "patient-form";
    }

    // Supprimer un patient
    @GetMapping("/patients-view/delete/{id}")
    public String deletePatient(@PathVariable Long id) {
        patientRepository.deleteById(id);
        return "redirect:/patients-view";
    }
}