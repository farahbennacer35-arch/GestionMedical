package tn.iit.gestiondedoctor.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PATIENT-SERVICE")
public interface PatientFeign {

    @GetMapping("/patients/{id}")
    Object getPatientById(@PathVariable Long id);
}
