package com.tushar.behavioral.pattern.adaptor;

//The adapter connects these two incompatible interfaces.
public class MediaAdapter implements MediaPlayer {

    AdvancedMediaPlayer advancedPlayer;

    public MediaAdapter() {
        advancedPlayer = new AdvancedMediaPlayer();
    }

    @Override
    public void play(String audioType, String fileName) {

        if (audioType.equalsIgnoreCase("mp4")) {
            advancedPlayer.playMp4(fileName);
        }

    }
}