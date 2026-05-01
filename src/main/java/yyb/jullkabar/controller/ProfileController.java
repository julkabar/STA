package yyb.jullkabar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import yyb.jullkabar.model.User;
import yyb.jullkabar.repository.UserRepository;

import java.security.Principal;

@Controller
public class ProfileController {

    @Autowired
    private UserRepository userRepo;

    @GetMapping("/profile")
    public String profile(Model model, Principal principal) {

        User user = userRepo.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        model.addAttribute("user", user);
        return "profile";
    }

    @PostMapping("/profile")
    public String update(User updated, Principal principal) {

        User user = userRepo.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFirstName(updated.getFirstName());
        user.setLastName(updated.getLastName());
        user.setAge(updated.getAge());
        user.setGender(updated.getGender());
        user.setAddress(updated.getAddress());
        user.setWebsite(updated.getWebsite());

        userRepo.save(user);

        return "redirect:/?success=Profile updated successfully!";
    }
}
