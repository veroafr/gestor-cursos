
package com.veronica.devweb2.controller;

import com.veronica.devweb2.model.Categoria;
import com.veronica.devweb2.model.Curso;
import com.veronica.devweb2.repository.CategoriaRepository;
import com.veronica.devweb2.repository.CursoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class HomeController {
    private final CategoriaRepository categoriaRepo;
    private final CursoRepository cursoRepo;

    public HomeController(CategoriaRepository categoriaRepo, CursoRepository cursoRepo) {
        this.categoriaRepo = categoriaRepo;
        this.cursoRepo = cursoRepo;
    }

    @GetMapping({"/", "/home"})
    public String home(@RequestParam(value = "q", required = false) String q, Model model) {
        List<Categoria> categorias = categoriaRepo.findAll();
        List<Curso> cursos = (q == null || q.isBlank()) ? cursoRepo.findAll() : cursoRepo.findByNomeContainingIgnoreCase(q);
        model.addAttribute("categorias", categorias);
        model.addAttribute("cursos", cursos);
        model.addAttribute("q", q == null ? "" : q);
        return "index";
    }

    @GetMapping("/categoria/{id}")
    public String porCategoria(@PathVariable Long id, Model model) {
        Categoria categoria = categoriaRepo.findById(id).orElse(null);
        if (categoria == null) { return "redirect:/"; }
        model.addAttribute("categorias", categoriaRepo.findAll());
        model.addAttribute("cursos", cursoRepo.findByCategoria(categoria));
        model.addAttribute("categoriaAtual", categoria);
        model.addAttribute("q", "");
        return "index";
    }
}
