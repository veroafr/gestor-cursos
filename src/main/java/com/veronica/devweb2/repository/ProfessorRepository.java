package com.veronica.devweb2.repository;
import com.veronica.devweb2.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProfessorRepository extends JpaRepository<Professor, Long> { }
