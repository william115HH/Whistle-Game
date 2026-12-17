package com.example.backend.controller;

import org.springframework.web.bind.annotation.*;
import com.example.backend.repository.ReactionRepository;
import com.example.backend.model.Reaction;
import org.springframework.http.ResponseEntity;
import com.example.backend.dto.LeaderboardEntry;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@RestController
public class HelloController {

    private final ReactionRepository reactionRepo;

    public HelloController(ReactionRepository reactionRepo) {
        this.reactionRepo = reactionRepo;
    }
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, Whistle app";
    }

    @PostMapping("/api/reactions/submit")
    public ResponseEntity<String> submitReaction(@RequestParam String userID, @RequestParam long reactionTime){
        if(userID == null || userID.trim().isEmpty()){
            return ResponseEntity.badRequest().body("Username cannot be empty.");
        }

        if(userID.trim().length() > 20){
            return ResponseEntity.badRequest().body("Username cannot exceed 20 characters.");
        }

        if(reactionTime < 0 || reactionTime > 10000){
            return ResponseEntity.badRequest().body("Reaction time must be between 0 and 10000 ms.");
        }
        reactionRepo.save(new Reaction(userID.trim(), reactionTime));
        return ResponseEntity.ok("Reaction recorded for " + userID.trim() + ": " + reactionTime + " ms");
    }

    @GetMapping("/api/reactions/all")
    public List<Reaction> getAllReactions(){
        return reactionRepo.findAll();
    }

    @GetMapping("/api/reactions/leaderboard")
    public List<LeaderboardEntry> getLeaderboard(){
        return reactionRepo.findPersonalBests(PageRequest.of(0, 10));
    }

    @GetMapping("/api/reactions/personal-best")
    public ResponseEntity<?> getPersonalBest(@RequestParam String userID){
        return reactionRepo.findFirstByUserIDOrderByReactionTimeAsc(userID)
            .<ResponseEntity<?>>map(reaction -> ResponseEntity.ok(reaction))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
}