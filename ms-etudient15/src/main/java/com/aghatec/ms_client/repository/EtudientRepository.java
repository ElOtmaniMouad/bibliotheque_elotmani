package com.aghatec.ms_etudient15.repository;

import com.aghatec.ms_etudient15.entities.Etudient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudientRepository extends JpaRepository<Etudient, String> {}