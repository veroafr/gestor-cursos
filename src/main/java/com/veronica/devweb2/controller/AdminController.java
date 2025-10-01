
package com.veronica.devweb2.controller;

import com.veronica.devweb2.model.Categoria;
import com.veronica.devweb2.model.Curso;
import com.veronica.devweb2.model.Professor;
import com.veronica.devweb2.repository.CategoriaRepository;
import com.veronica.devweb2.repository.CursoRepository;
import com.veronica.devweb2.repository.ProfessorRepository;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProfessorRepository professorRepo;
    private final CategoriaRepository categoriaRepo;
    private final CursoRepository cursoRepo;

    public AdminController(ProfessorRepository professorRepo, CategoriaRepository categoriaRepo, CursoRepository cursoRepo) {
        this.professorRepo = professorRepo;
        this.categoriaRepo = categoriaRepo;
        this.cursoRepo = cursoRepo;
    }

    @GetMapping
    public String dashboard() { return "admin-dashboard"; }

    @GetMapping("/professores")
    public String profList(Model model) {
        model.addAttribute("professores", professorRepo.findAll());
        model.addAttribute("professor", new Professor());
        return "admin-professores";
    }

    @PostMapping("/professores")
    public String profSave(@ModelAttribute("professor") @Valid Professor professor, BindingResult br) {
        if (br.hasErrors()) return "admin-professores";
        professorRepo.save(professor);
        return "redirect:/admin/professores";
    }

    @GetMapping("/professores/editar/{id}")
    public String profEdit(@PathVariable Long id, Model model) {
        model.addAttribute("professor", professorRepo.findById(id).orElse(new Professor()));
        model.addAttribute("professores", professorRepo.findAll());
        return "admin-professores";
    }

    @PostMapping("/professores/excluir/{id}")
    public String profDelete(@PathVariable Long id) {
        professorRepo.deleteById(id);
        return "redirect:/admin/professores";
    }

    @GetMapping("/categorias")
    public String catList(Model model) {
        model.addAttribute("categorias", categoriaRepo.findAll());
        model.addAttribute("categoria", new Categoria());
        return "admin-categorias";
    }

    @PostMapping("/categorias")
    public String catSave(@ModelAttribute("categoria") @Valid Categoria categoria, BindingResult br) {
        if (br.hasErrors()) return "admin-categorias";
        categoriaRepo.save(categoria);
        return "redirect:/admin/categorias";
    }

    @GetMapping("/categorias/editar/{id}")
    public String catEdit(@PathVariable Long id, Model model) {
        model.addAttribute("categoria", categoriaRepo.findById(id).orElse(new Categoria()));
        model.addAttribute("categorias", categoriaRepo.findAll());
        return "admin-categorias";
    }

    @PostMapping("/categorias/excluir/{id}")
    public String catDelete(@PathVariable Long id) {
        categoriaRepo.deleteById(id);
        return "redirect:/admin/categorias";
    }

    @GetMapping("/cursos")
    public String cursoList(Model model) {
        model.addAttribute("cursos", cursoRepo.findAll());
        model.addAttribute("categorias", categoriaRepo.findAll());
        model.addAttribute("professores", professorRepo.findAll());
        return "admin-cursos";
    }

    @PostMapping("/cursos")
    public String cursoSave(@RequestParam(required = false) Long id,
                            @RequestParam String nome,
                            @RequestParam(required = false) String descricao,
                            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataInicio,
                            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataFinal,
                            @RequestParam(required = false) String imagem,
                            @RequestParam Long professorId,
                            @RequestParam Long categoriaId) {

        Curso c = (id != null) ? cursoRepo.findById(id).orElse(new Curso()) : new Curso();
        c.setNome(nome);
        c.setDescricao(descricao);
        c.setDataInicio(dataInicio);
        c.setDataFinal(dataFinal);
        c.setImagem(imagem);
        professorRepo.findById(professorId).ifPresent(c::setProfessor);
        categoriaRepo.findById(categoriaId).ifPresent(c::setCategoria);
        cursoRepo.save(c);
        return "redirect:/admin/cursos";
    }

    @GetMapping("/cursos/editar/{id}")
    public String cursoEdit(@PathVariable Long id, Model model) {
        model.addAttribute("cursoEdit", cursoRepo.findById(id).orElse(null));
        model.addAttribute("cursos", cursoRepo.findAll());
        model.addAttribute("categorias", categoriaRepo.findAll());
        model.addAttribute("professores", professorRepo.findAll());
        return "admin-cursos";
    }

    @PostMapping("/cursos/excluir/{id}")
    public String cursoDelete(@PathVariable Long id) {
        cursoRepo.deleteById(id);
        return "redirect:/admin/cursos";
    }
}
