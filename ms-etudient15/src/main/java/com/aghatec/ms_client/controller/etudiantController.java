package com.aghatec.ms_etudient15.controller;

import com.aghatec.ms_etudient15.entities.Etudient;
import com.aghatec.ms_etudient15.services.EtudientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class etudientController {

    private final EtudientService etudientService;


    @GetMapping("/etudients")
    public List<Etudient> getEtudients(){
        return etudientService.getEtudients();
    }

    @GetMapping("/etudients/{id}")
    public Optional<Etudient> getEtudient(@PathVariable String id) {
        return etudientService.getEtudient(id);
    }

    @PostMapping("/etudients")
    public Etudient addEtudient(@RequestBody Etudient etudient){
        return  etudientService.addEtudient(etudient);
    }

    @DeleteMapping("/etudients/{id}")
    public String removeetudient(@PathVariable String id){
        etudientService.removeetudient(id);
        return "Etudient removed Successfully";
    }
}
