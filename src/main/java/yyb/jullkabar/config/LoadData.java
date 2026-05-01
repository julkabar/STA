package yyb.jullkabar.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import yyb.jullkabar.model.Comment;
import yyb.jullkabar.model.Post;
import yyb.jullkabar.model.User;
import yyb.jullkabar.repository.CommentRepository;
import yyb.jullkabar.repository.PostRepository;
import yyb.jullkabar.repository.UserRepository;

import java.util.List;
import java.util.Random;

@Configuration
public class LoadData {

    @Bean
    CommandLineRunner initData(UserRepository userRepo,
                               PostRepository postRepo,
                               CommentRepository commentRepo,
                               PasswordEncoder encoder) {

        return args -> {

            if (userRepo.count() > 0) return;

            User alice = new User();
            alice.setUsername("Alice");
            alice.setEmail("alice@gmail.com");
            alice.setPassword(encoder.encode("pass123"));

            User bob = new User();
            bob.setUsername("Bob");
            bob.setEmail("bob@gmail.com");
            bob.setPassword(encoder.encode("pass123"));

            User charlie = new User();
            charlie.setUsername("Charlie");
            charlie.setEmail("charlie@gmail.com");
            charlie.setPassword(encoder.encode("pass123"));

            userRepo.saveAll(List.of(alice, bob, charlie));

            List<User> users = userRepo.findAll();

            for (int i = 1; i <= 10; i++) {
                Post post = new Post();
                post.setTitle("Post " + i);
                post.setBody("Content of post " + i);

                User author = users.get(i % users.size());
                post.setUser(author);

                postRepo.save(post);
            }

            List<Post> posts = postRepo.findAll();
            Random random = new Random();

            int commentId = 1;

            for (Post post : posts) {

                int count = 1 + random.nextInt(3); // 1–3 коментарі

                for (int i = 0; i < count; i++) {

                    Comment comment = new Comment();
                    comment.setMessage("Comment " + commentId + " for post " + post.getId());

                    User user = users.get(random.nextInt(users.size()));
                    comment.setName(user.getUsername());
                    comment.setPost(post);

                    commentRepo.save(comment);
                    commentId++;
                }
            }

            System.out.println("—————[TEST DATA LOADED]—————");
        };
    }
}
