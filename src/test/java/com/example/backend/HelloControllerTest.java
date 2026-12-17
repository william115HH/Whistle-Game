package com.example.backend;

import java.util.List;
import java.util.Optional;

import com.example.backend.controller.HelloController;
import com.example.backend.repository.ReactionRepository;
import com.example.backend.model.Reaction;
import com.example.backend.dto.LeaderboardEntry;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.data.domain.Pageable;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static
org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static
org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static
org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static
org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static
org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@WebMvcTest(HelloController.class)
public class HelloControllerTest {
    
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReactionRepository reactionRepo;

    @Test
    public void negativeReactionTimeTest() throws Exception {
        mockMvc.perform(post("/api/reactions/submit")
                .param("userID", "testUser")
                .param("reactionTime", "-100"))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void emptyUsernameTest() throws Exception {
        mockMvc.perform(post("/api/reactions/submit")
                .param("userID", "")
                .param("reactionTime", "250"))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void longUsernameTest() throws Exception {
        String longUsername = "thisusernameiswaytoolong";
        mockMvc.perform(post("/api/reactions/submit")
                .param("userID", longUsername)
                .param("reactionTime", "250"))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void highReactionTimeTest() throws Exception {
        mockMvc.perform(post("/api/reactions/submit")
                .param("userID", "testUser")
                .param("reactionTime", "15000"))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void validReactionTest() throws Exception {
        mockMvc.perform(post("/api/reactions/submit")
                .param("userID", "testUser")
                .param("reactionTime", "250"))
                .andExpect(status().isOk())
                .andExpect(content().string("Reaction recorded for testUser: 250 ms"));
    }

    @Test
    public void invalidReactionNotSaved() throws Exception {
        mockMvc.perform(post("/api/reactions/submit")
                .param("userID", "testUser")
                .param("reactionTime", "-100"))
                .andExpect(status().isBadRequest());

        verify(reactionRepo, never()).save(any(Reaction.class));
    }

    @Test
    public void validReactionSaved() throws Exception {
        mockMvc.perform(post("/api/reactions/submit")
                .param("userID", "testUser")
                .param("reactionTime", "250"))
                .andExpect(status().isOk());

        verify(reactionRepo, times(1)).save(any(Reaction.class));
    }

    @Test
    public void leaderboardShouldReturnPersonalBests() throws Exception {

    LeaderboardEntry william = new LeaderboardEntry() {
        @Override
        public String getUserID() {
            return "William";
        }

        @Override
        public Long getReactionTime() {
            return 200L;
        }
    };

    LeaderboardEntry alex = new LeaderboardEntry() {
        @Override
        public String getUserID() {
            return "Alex";
        }

        @Override
        public Long getReactionTime() {
            return 250L;
        }
    };

    when(reactionRepo.findPersonalBests(any(Pageable.class)))
        .thenReturn(List.of(william, alex));

    mockMvc.perform(get("/api/reactions/leaderboard"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(2))
        .andExpect(jsonPath("$[0].userID").value("William"))
        .andExpect(jsonPath("$[0].reactionTime").value(200))
        .andExpect(jsonPath("$[1].userID").value("Alex"))
        .andExpect(jsonPath("$[1].reactionTime").value(250));
}

    @Test
    public void personalBestReturnFastestReaction() throws Exception {
        Reaction best = new Reaction ("test", 150);

        when(reactionRepo.findFirstByUserIDOrderByReactionTimeAsc("test"))
            .thenReturn(Optional.of(best));
        
        mockMvc.perform(get("/api/reactions/personal-best")
                .param("userID", "test"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.userID").value("test"))
            .andExpect(jsonPath("$.reactionTime").value(150));
    }

    @Test
    public void personalBestNotFound() throws Exception{
        when(reactionRepo.findFirstByUserIDOrderByReactionTimeAsc("nonexistent"))
            .thenReturn(Optional.empty());
        
        mockMvc.perform(get("/api/reactions/personal-best")
                .param("userID", "UnknownPlayer"))
            .andExpect(status().isNotFound());
    }

    @Test
    public void zeroReactionTimeShouldReturnBadRequest() throws Exception {
        mockMvc.perform(post("/api/reactions/submit")
                .param("userID", "William")
                .param("reactionTime", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(
                    "Reaction time must be between 1 and 10000 ms."
                ));

        verify(reactionRepo, never()).save(any(Reaction.class));
    }

    @Test
    public void minimumReactionTimeShouldBeAccepted() throws Exception {
        mockMvc.perform(post("/api/reactions/submit")
                .param("userID", "William")
                .param("reactionTime", "1"))
                .andExpect(status().isOk());

        verify(reactionRepo, times(1)).save(any(Reaction.class));
    }
}
