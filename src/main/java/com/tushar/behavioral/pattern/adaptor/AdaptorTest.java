package com.tushar.behavioral.pattern.adaptor;

public class AdaptorTest {

    public static void main(String[] args) {

        MediaPlayer player = new MediaAdapter();

        player.play("mp4", "movie.mp4");

    }
}
