package yyb.jullkabar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import yyb.jullkabar.model.Comment;
import yyb.jullkabar.model.Post;
import yyb.jullkabar.repository.CommentRepository;
import yyb.jullkabar.repository.PostRepository;

@Controller
public class CommentController {

    @Autowired
    private CommentRepository commentRepo;

    @Autowired
    private PostRepository postRepo;

    @PostMapping("/comment")
    public String addComment(Long postId, Comment comment, Model model) {

        Post post = postRepo.findById(postId).get();
        comment.setPost(post);

        commentRepo.save(comment);

        model.addAttribute("success", "Comment added to the Post successfully!");
        return "redirect:/";
    }
}
