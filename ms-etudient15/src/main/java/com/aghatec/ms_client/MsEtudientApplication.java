package com.aghatec.ms_etudient15;

import com.aghatec.ms_etudient15.entities.Etudient;
import com.aghatec.ms_etudient15.repository.EtudientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.etudient.discovery.EnableDiscoveryEtudient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryEtudiant
public class MsEtudiantApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsEtudientApplicationApplication.class, args);
	}

    @Bean
    CommandLineRunner init
            (EtudientRepository etudientRepository) {
        return args -> {
            System.out.println("Bonjour");
            Etudient c1 = Etudient.builder()
                    .Etudient("c1")
                    .name("hamza")
                    .email("hamza@gmail.com")
                    .build();
            Etudient c2 = Etudient.builder()
                    .idEtudient("c2")
                    .name("ali")
                    .email("ali@gmail.com")
                    .build();

            etudientRepository.save(c1);
            etudientRepository.save(c2);


        };
    }

}
