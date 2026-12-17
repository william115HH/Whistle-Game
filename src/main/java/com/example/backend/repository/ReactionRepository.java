package com.example.backend.repository;

import com.example.backend.model.Reaction;
import com.example.backend.dto.LeaderboardEntry;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;



public interface ReactionRepository extends JpaRepository<Reaction, Long> {
    @Query("""
        SELECT r.userID AS userID,
               MIN(r.reactionTime) AS reactionTime
        FROM Reaction r
        GROUP BY r.userID
        ORDER BY MIN(r.reactionTime) ASC
    """)
    List<LeaderboardEntry> findPersonalBests(Pageable pageable);
    Optional<Reaction> findFirstByUserIDOrderByReactionTimeAsc(String userID);

}
