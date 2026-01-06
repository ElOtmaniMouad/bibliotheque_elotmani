package com.aghatec.ms_emprunt15;
import com.aghatec.ms_emprunt15.entities.EtudientDTO;
import org.springframework.cloud.openfeign.FeignEtudient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignEtudient(name = "ms-etudient")
public interface EtudientOpenFeign {

    @GetMapping("/api/auth/etudients")
    List<EtudientDTO> findAll();

    @GetMapping("/api/auth/etudinets/{id}")
    EtudientDTO findById(@PathVariable("id") String id);
}

