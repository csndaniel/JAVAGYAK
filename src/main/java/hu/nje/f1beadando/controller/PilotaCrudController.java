package hu.nje.f1beadando.controller;

import hu.nje.f1beadando.model.Pilota;
import hu.nje.f1beadando.repository.PilotaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/crud/pilota")
public class PilotaCrudController {

    private final PilotaRepository pilotaRepo;

    public PilotaCrudController(PilotaRepository pilotaRepo) {
        this.pilotaRepo = pilotaRepo;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("pageTitle", "Pilóta CRUD");
        model.addAttribute("pilotak", pilotaRepo.findAll());
        return "crud/pilota-list";
    }

    @GetMapping("/uj")
    public String ujForm(Model model) {
        model.addAttribute("pageTitle", "Új pilóta");
        model.addAttribute("pilota", new Pilota());
        return "crud/pilota-form";
    }

    @PostMapping("/uj")
    public String uj(@ModelAttribute("pilota") Pilota pilota) {
        pilotaRepo.save(pilota);
        return "redirect:/crud/pilota";
    }

    @GetMapping("/{id}/szerkeszt")
    public String szerkeszt(@PathVariable Long id, Model model) {
        Pilota p = pilotaRepo.findById(id).orElseThrow();
        model.addAttribute("pageTitle", "Pilóta szerkesztése");
        model.addAttribute("pilota", p);
        return "crud/pilota-form";
    }

    @PostMapping("/{id}/szerkeszt")
    public String ment(@PathVariable Long id, @ModelAttribute Pilota pilota) {
        pilota.setId(id);
        pilotaRepo.save(pilota);
        return "redirect:/crud/pilota";
    }

    @PostMapping("/{id}/torles")
    public String torol(@PathVariable Long id) {
        pilotaRepo.deleteById(id);
        return "redirect:/crud/pilota";
    }
}
