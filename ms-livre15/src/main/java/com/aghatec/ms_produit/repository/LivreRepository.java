package com.aghatec.ms_livre15.repository;

import com.aghatec.ms_livre15.entities.Livre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivreRespository extends JpaRepository<Livre, String> { }