package com.aghatec.ms_livre15;

import com.aghatec.ms_livre15.entities.Livre;
import com.aghatec.ms_livre15.repository.LivreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryEtudient
public class MsLivreApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsLivreApplication.class, args);
	}

    @Bean
    CommandLineRunner start(LivreRepository livreRepository) {
        return args -> {
            System.out.println("Bonjour");
            Livre liv1 = Livre.builder()
                    .id("liv1")
                    .titre("les mesirables")
                    .description("a frensh book")
                    .auteur(hugo)
                    .build();

            Livre liv2 = Livre.builder()
                    .id("liv2")
                    .titre("1983")
                    .description("about war")
                    .auteur(putin)
                    .build();


            livreRepository.save(liv2);
            livreRepository.save(liv1);


        };
    }

}