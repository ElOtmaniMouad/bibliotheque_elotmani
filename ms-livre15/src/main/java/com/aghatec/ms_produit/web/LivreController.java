package com.aghatec.ms_livre15.web;


import com.aghatec.ms_livre15.entities.Livre;
import com.aghatec.ms_livre15.repository.LivreRepository;
import com.aghatec.ms_livre15.services.LivreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class LivreController {

    private final LivreService livreService;

    @GetMapping("/livres")
    public List<Livre> getLivres(){
        return livreService.getLivres();
    }


    @GetMapping("/livres/{id}")
    public Optional<Livre> getLivre(@PathVariable String id){
        return livreService.getLivre(id);
    }

    @PostMapping("/livres")
    public Livre addLivre(@RequestBody Livre livre){
        return livreService.addLivre(livre);
    }

    @DeleteMapping("/livres/{id}")
    public String removeLivre(@PathVariable String id){
        livreService.removeLivre(id);
        return  "livre removed successfully";
    }
produit


}
