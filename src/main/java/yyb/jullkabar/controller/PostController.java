package yyb.jullkabar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import yyb.jullkabar.model.Post;
import yyb.jullkabar.model.User;
import yyb.jullkabar.repository.PostRepository;
import yyb.jullkabar.repository.UserRepository;

import java.security.Principal;

@Controller
public class PostController {

    @Autowired
    private PostRepository postRepo;

    @Autowired
    private UserRepository userRepo;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("posts", postRepo.findAll());
        return "index";
    }

    @GetMapping("/post/{id}")
    public String viewPost(@PathVariable Long id, Model model) {

        Post post = postRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        model.addAttribute("post", post);
        return "post";
    }

    @PostMapping("/post")
    public String create(Post post, Principal principal) {

        User user = userRepo.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        post.setUser(user);
        postRepo.save(post);

        return "redirect:/?success=Blog Post posted successfully!";
    }
}
