package yyb.jullkabar.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import yyb.jullkabar.model.User;
import yyb.jullkabar.repository.UserRepository;


import java.util.Optional;
import java.util.UUID;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder encoder;

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String logout,
                            Model model) {

        if (error != null)
            model.addAttribute("error", "Invalid username/password, Try again!");

        if (logout != null)
            model.addAttribute("error", "You must be logged in first!");

        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(User user,
                           @RequestParam("confirmPassword") String confirmPassword,
                           HttpServletRequest request,
                           Model model) {

        String pass = user.getPassword().trim();
        String confirm = confirmPassword.trim();

        if (!pass.equals(confirm)) {
            model.addAttribute("error", "The password and its confirm are not the same");
            return "register";
        }

        user.setPassword(encoder.encode(pass));
        userRepo.save(user);

        try {
            request.login(user.getUsername(), pass);
        } catch (ServletException e) {
            e.printStackTrace();
            model.addAttribute("error", "Auto login failed");
            return "login";
        }

        return "redirect:/";
    }

    @GetMapping("/forgot-password")
    public String forgotPage() {
        return "forgot-password";
    }

    @PostMapping("/forgot-password")
    public String forgot(String email, Model model) {

        Optional<User> user = userRepo.findByEmail(email);

        if (user.isEmpty()) {
            model.addAttribute("error", "No account with that email address exists.");
            return "forgot-password";
        }

        String token = UUID.randomUUID().toString();
        user.get().setResetToken(token);
        userRepo.save(user.get());

        model.addAttribute("token", token);
        model.addAttribute("success", "Reset token:" + token);
        return "forgot-password";
    }

    @GetMapping("/reset-password/{token}")
    public String resetPage(@PathVariable String token,
                            RedirectAttributes redirectAttributes) {

        redirectAttributes.addFlashAttribute(
                "error",
                "Password reset token is invalid or has expired."
        );

        return "redirect:/forgot-password";
    }
}