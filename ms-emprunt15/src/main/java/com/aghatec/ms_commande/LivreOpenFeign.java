package com.aghatec.ms_emprunt15;

import com.aghatec.ms_emprunt15.entities.LivreDTO;
import org.springframework.cloud.openfeign.FeignEtudient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignEtudient(name = "ms-livre")
public interface LivreOpenFeign {

    @GetMapping("/api/livres")
    List<LivreDTO> findAll();

    @GetMapping("/api/livres/{id}")
    LivreDTO findById(@PathVariable("id") String id);
}