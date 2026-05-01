package yyb.jullkabar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import yyb.jullkabar.model.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {}
