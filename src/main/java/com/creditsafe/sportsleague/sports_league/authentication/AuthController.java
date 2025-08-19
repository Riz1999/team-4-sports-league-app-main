package com.creditsafe.sportsleague.sports_league.authentication;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.regex.Pattern;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/auth")
    public ModelAndView showAuthPage() {
        ModelAndView modelAndView = new ModelAndView("authentication/auth");
        modelAndView.addObject("user", new Users());
        return modelAndView;
    }
    @GetMapping("/logout")
    public String logout() {
        return "redirect:/home";
    }

    @PostMapping("/auth/register")
    public String registerUser(@Valid Users user, Model model) {
        String email = user.getEmail().toLowerCase();  // Email converted to lowercase
        user.setEmail(email);
        if (userRepository.existsByEmail(user.getEmail())) {
            user.setEmail("");
            user.setFullName("");
            model.addAttribute("user", user);
            model.addAttribute("error", "Email is already taken!");
            return "authentication/auth";
        }
        if (!email.endsWith("@creditsafe.uk")) {
            user.setEmail("");
            user.setFullName("");
            model.addAttribute("user", user);
            model.addAttribute("error", "Email must end with @creditsafe.uk");
            return "authentication/auth";
        }

        String password = user.getPassword();
        String passwordPattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
        if (!Pattern.matches(passwordPattern, password)) {
            model.addAttribute("user", user);
            model.addAttribute("error", "Password must be at least 8 characters long, contain at least one uppercase letter, one lowercase letter, one number, and one special character.");
            return "authentication/auth";
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        Roles userRole = roleRepository.findByName("USER");
        user.addRole(userRole);
        user.setEnabled(1);
        userRepository.save(user);

        return "redirect:/auth?success=true";
    }
}
