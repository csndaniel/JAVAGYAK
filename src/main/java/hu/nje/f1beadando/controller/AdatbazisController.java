package hu.nje.f1beadando.controller;

import hu.nje.f1beadando.repository.EredmenyRepository;
import hu.nje.f1beadando.repository.PilotaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdatbazisController {

    private final PilotaRepository pilotaRepo;
    private final EredmenyRepository eredmenyRepo;

    public AdatbazisController(PilotaRepository pilotaRepo, EredmenyRepository eredmenyRepo) {
        this.pilotaRepo = pilotaRepo;
        this.eredmenyRepo = eredmenyRepo;
    }

    @GetMapping("/adatbazis")
    public String showDb(Model model) {
        model.addAttribute("pageTitle", "Adatbázis");
        model.addAttribute("pilotak", pilotaRepo.findAll());
        model.addAttribute("eredmenyek", eredmenyRepo.findAll());
        return "adatbazis";
    }
}
