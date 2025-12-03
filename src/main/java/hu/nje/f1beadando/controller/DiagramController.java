package hu.nje.f1beadando.controller;

import hu.nje.f1beadando.repository.EredmenyRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class DiagramController {

    private final EredmenyRepository eredmenyRepo;

    public DiagramController(EredmenyRepository eredmenyRepo) {
        this.eredmenyRepo = eredmenyRepo;
    }

    @GetMapping("/diagram")
    public String diagram(Model model) {
        Map<String, Long> stat = eredmenyRepo.findAll().stream()
                .collect(Collectors.groupingBy(e -> e.getMotor() == null ? "Ismeretlen" : e.getMotor().trim(),
                        Collectors.counting()));
        model.addAttribute("pageTitle", "Diagram");
        model.addAttribute("labels", stat.keySet());
        model.addAttribute("values", stat.values());
        return "diagram";
    }
}
