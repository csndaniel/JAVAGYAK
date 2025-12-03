package hu.nje.f1beadando.controller;

import hu.nje.f1beadando.model.Uzenet;
import hu.nje.f1beadando.repository.UzenetRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class KapcsolatController {

    private final UzenetRepository uzenetRepo;

    public KapcsolatController(UzenetRepository uzenetRepo) {
        this.uzenetRepo = uzenetRepo;
    }

    @GetMapping("/kapcsolat")
    public String showForm(Model model) {
        model.addAttribute("pageTitle", "Kapcsolat");
        model.addAttribute("uzenet", new Uzenet());
        return "kapcsolat";
    }

    @PostMapping("/kapcsolat")
    public String send(@Valid @ModelAttribute("uzenet") Uzenet uzenet,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Kapcsolat");
            return "kapcsolat";
        }
        uzenetRepo.save(uzenet);
        return "redirect:/kapcsolat?ok";
    }

    @GetMapping("/uzenetek")
    public String uzenetek(Model model) {
        model.addAttribute("pageTitle", "Üzenetek");
        model.addAttribute("uzenetek", uzenetRepo.findAllByOrderByKuldesIdejeDesc());
        return "uzenetek";
    }
}
