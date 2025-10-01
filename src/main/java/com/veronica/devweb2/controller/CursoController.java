
package com.veronica.devweb2.controller;

import com.veronica.devweb2.model.Curso;
import com.veronica.devweb2.repository.CursoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class CursoController {
    private final CursoRepository cursoRepo;
    public CursoController(CursoRepository cursoRepo) { this.cursoRepo = cursoRepo; }

    @GetMapping("/curso/{id}")
    public String detalhes(@PathVariable Long id, Model model) {
        Curso curso = cursoRepo.findById(id).orElse(null);
        if (curso == null) return "redirect:/";
        model.addAttribute("curso", curso);
        return "curso-detalhe";
    }
}
