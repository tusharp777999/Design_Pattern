package com.tushar.structural.pattern.facade;

public class DVDPlayer {

    public void turnOn() {
        System.out.println("DVD Player is ON");
    }

    public void play(String movie) {
        System.out.println("Playing movie: " + movie);
    }

    public void stop() {
        System.out.println("Movie stopped");
    }

    public void turnOff() {
        System.out.println("DVD Player is OFF");
    }
}
