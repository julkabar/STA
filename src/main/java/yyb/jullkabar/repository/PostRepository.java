package yyb.jullkabar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import yyb.jullkabar.model.Post;

public interface PostRepository extends JpaRepository<Post, Long> {}
