package tn.iit.gestiondedoctor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppointmentViewController {

    @GetMapping("/appointments/view")
    public String view() {
        return "appointments";
    }
}
