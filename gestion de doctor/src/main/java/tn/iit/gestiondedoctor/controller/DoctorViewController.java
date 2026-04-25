package tn.iit.gestiondedoctor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import tn.iit.gestiondedoctor.repository.DoctorRepository;

@Controller
public class DoctorViewController {
    @GetMapping("/doctors/view")
    public String viewDoctors() {
        return "doctors";
    }
}
