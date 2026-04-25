package tn.iit.gestiondedoctor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class GestionDeDoctorApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionDeDoctorApplication.class, args);
    }

}
