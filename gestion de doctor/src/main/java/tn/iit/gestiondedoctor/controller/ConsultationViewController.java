package tn.iit.gestiondedoctor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ConsultationViewController {

    @GetMapping("/consultations/view")
    public String consultationsView() {
        return "consultations";
    }
}