package com.veronica.devweb2.repository;
import com.veronica.devweb2.model.Curso;
import com.veronica.devweb2.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByNomeContainingIgnoreCase(String termo);
    List<Curso> findByCategoria(Categoria categoria);
}
