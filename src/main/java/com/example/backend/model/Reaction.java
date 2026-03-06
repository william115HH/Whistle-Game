package com.example.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Reaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userID;
    private long reactionTime;
    private LocalDateTime timeStamp;

    public Reaction()
    {
        timeStamp = LocalDateTime.now();
    }

    public Reaction(String userID, long reactionTime)
    {
        this.userID = userID;
        this.reactionTime = reactionTime;
        this.timeStamp = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }
    public String getUserID() {
        return userID;
    }
    public void setUserID(String userID) {
        this.userID = userID;
    }
    public long getReactionTime() {
        return reactionTime;
    }
    public void setReactionTime(long reactionTime) {
        this.reactionTime = reactionTime;
    }
    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }
    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

}
