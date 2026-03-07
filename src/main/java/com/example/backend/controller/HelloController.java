package com.example.backend.controller;

import org.springframework.web.bind.annotation.*;
import com.example.backend.repository.ReactionRepository;
import com.example.backend.model.Reaction;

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
    public String submitReaction(@RequestParam String userID, @RequestParam long reactionTime){
        reactionRepo.save(new Reaction(userID, reactionTime));
        return "Reaction recorded for " + userID + ": " + reactionTime + " ms";
    }

    @GetMapping("/api/reactions/all")
    public List<Reaction> getAllReactions(){
        return reactionRepo.findAll();
    }

    @GetMapping("/api/reactions/leaderboard")
    public List<Reaction> getLeaderboard(){
        return reactionRepo.findAllByOrderByReactionTimeAsc();
    }
}