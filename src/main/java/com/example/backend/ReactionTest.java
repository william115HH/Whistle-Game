package com.example.backend;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
public class ReactionTest {
    public static void main (String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        Whistle whistle = new Whistle("src/main/resources/Whistle.wav");
        System.out.println("Press Enter to start, and press enter when you hear the whistle");
        scan.nextLine();
        System.out.println("Wait for the whistle");
        whistle.playSound();
        long startTime = System.currentTimeMillis();
        scan.nextLine();
        long reactionTime = System.currentTimeMillis() - startTime;
        System.out.println("Reaction Time: " + reactionTime + " ms");
        sendToBackend("Player1", reactionTime);
    }

    public static void sendToBackend(String player, long reactionTime) throws Exception{
        String urlString = "http://localhost:8080/api/reactions/submit?userID=" + player + "&reactionTime=" + reactionTime;
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.getResponseCode();
        System.out.println("Reaction submitted");
    }
}
