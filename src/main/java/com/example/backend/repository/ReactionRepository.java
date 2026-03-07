package com.example.backend.repository;

import com.example.backend.model.Reaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReactionRepository extends JpaRepository<Reaction, Long> {
    List<Reaction> findAllByOrderByReactionTimeAsc();
}
