package hu.nje.f1beadando.controller;

import hu.nje.f1beadando.repository.AppUserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AppUserRepository userRepo;

    public AdminController(AppUserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @GetMapping
    public String adminHome(Model model) {
        model.addAttribute("pageTitle", "Admin");
        model.addAttribute("users", userRepo.findAll());
        return "admin/index";
    }
}
