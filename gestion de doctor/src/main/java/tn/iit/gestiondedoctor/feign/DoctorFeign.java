package tn.iit.gestiondedoctor.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "DOCTOR-SERVICE")
public interface DoctorFeign {

    @GetMapping("/doctors/{id}")
    Object getDoctorById(@PathVariable Long id);
}
