package com.aghatec.ms_emprunt15.repository;
import com.aghatec.ms_emprunt15.entities.Emprunt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {
    List<Emprunt> findByIdEtudiant(String idEtudinat);
}