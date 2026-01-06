package com.aghatec.ms_emprunt15.controller;

import com.aghatec.ms_emprunt15.entities.Emprunt;
import com.aghatec.ms_emprunt15.repository.EmpruntRepository;
import com.aghatec.ms_emprunt15.services.EmpruntService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EmpruntController {

    private final EmpruntService  empruntService;

    @GetMapping("/emprunts")
    public List<Emprunt> getEmprunts(){
        return empruntService.getEmprunts();
    }
    @GetMapping("/emprunts/{id}")
    public Emprunt getEmprunt(@PathVariable Long id){
        return empruntService.getEmprunt(id);
    }
    @PostMapping("/emprunts")
    public Emprunt addEmprunt(@RequestBody Emprunt emprunt){
        return empruntService.addEmprunt(emprunt);
    }
    @DeleteMapping("/emprunts/{id}")
    public String removeEmprunt(@PathVariable Long id){
        empruntService.removeEmprunt(id);
        return  "Commande deleted successfullt";
    }
    @GetMapping("/emprunts/userId/{id}")
    public List<Emprunt> getUseremprunts(@PathVariable String id){
        return commandService.getUserCommandes(id);
    }


}