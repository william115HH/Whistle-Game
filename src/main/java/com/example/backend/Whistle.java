package com.example.backend;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class Whistle {

    private Clip clip;

    public Whistle(String filePath) {
        try {
            File soundFile = new File(filePath);
            AudioInputStream audio = AudioSystem.getAudioInputStream(soundFile);
            clip = AudioSystem.getClip();
            clip.open(audio);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public void playSound() throws Exception {
        Thread.sleep(1000+(int)(Math.random()*3000));
        clip.start();
    }
}
