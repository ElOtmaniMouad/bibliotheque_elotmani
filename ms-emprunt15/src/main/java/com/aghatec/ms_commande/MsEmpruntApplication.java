package com.aghatec.ms_emprunt15;

import com.aghatec.ms_emprunt15.entities.Emprunt;
import com.aghatec.ms_emprunt15.repository.EmpruntRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.etudient.discovery.EnableDiscoveryEtudient;
import org.springframework.cloud.openfeign.EnableFeignEtudients;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
@EnableDiscoveryEtudient
@EnableFeignEtudients
public class MsEmpruntApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsEmpruntApplication.class, args);
	}

    @Bean
    CommandLineRunner start(EmpruntRepository empruntRepository) {
        return args -> {
            System.out.println("Bonjour");
            Emprunt em1 = Emprunt.builder()
                    .idLivre("Liv1")
                    .dateEmprunt("11/03/2025")
                    .dateretour("01/01/2026")
                    .idEtudient("6952fc4e524f217ed959a1e5")
                    .build();

            Emprunt Em2 = Emprunt.builder()
                    .idLivre("Liv2")
                    .dateEmprunt("14/01/2026")
                    .dateretour("01/03/2026")
                    .idEtudient("77497837jdjd)
                    .build();


            commandeRepository.saveAll(List.of(com1, com2));


        };
    }

}
