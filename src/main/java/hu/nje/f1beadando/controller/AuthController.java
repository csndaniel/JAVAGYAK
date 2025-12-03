package hu.nje.f1beadando.controller;

import hu.nje.f1beadando.model.AppUser;
import hu.nje.f1beadando.repository.AppUserRepository;
import jakarta.validation.constraints.NotBlank;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final AppUserRepository userRepo;
    private final PasswordEncoder encoder;

    public AuthController(AppUserRepository userRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    public static class RegistrationForm {
        @NotBlank
        private String username;
        @NotBlank
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("pageTitle", "Bejelentkezés");
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("pageTitle", "Regisztráció");
        model.addAttribute("regForm", new RegistrationForm());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("regForm") RegistrationForm form, Model model) {
        if (form.getUsername() == null || form.getUsername().isBlank()
                || form.getPassword() == null || form.getPassword().isBlank()) {
            model.addAttribute("pageTitle", "Regisztráció");
            model.addAttribute("error", "Felhasználónév és jelszó kötelező.");
            return "register";
        }
        if (userRepo.findByUsername(form.getUsername()).isPresent()) {
            model.addAttribute("pageTitle", "Regisztráció");
            model.addAttribute("error", "A felhasználónév már létezik.");
            return "register";
        }
        AppUser u = new AppUser();
        u.setUsername(form.getUsername());
        u.setPassword(encoder.encode(form.getPassword()));
        u.setRole("ROLE_USER");
        u.setEnabled(true);
        userRepo.save(u);
        return "redirect:/login?regok";
    }
}
