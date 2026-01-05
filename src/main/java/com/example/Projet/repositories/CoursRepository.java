package com.example.Projet.repositories;


import com.example.Projet.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
    List<Cours> findByInstructeurId(Long instructeurId);
    Cours findByCode(String code);
}
