package hu.nje.f1beadando.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("pageTitle", "F1 Beadandó - Főoldal");
        return "index";
    }

    @GetMapping("/api-doc")
    public String apiDoc(Model model) {
        model.addAttribute("pageTitle", "REST API dokumentáció");
        return "api-doc";
    }
}
