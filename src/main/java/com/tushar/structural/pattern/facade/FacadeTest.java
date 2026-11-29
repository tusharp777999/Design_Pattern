package com.tushar.structural.pattern.facade;

public class FacadeTest {
    static void main(String[] args) {

        TV tv = new TV();

        SoundSystem sound = new SoundSystem();

        DVDPlayer dvd = new DVDPlayer();

        HomeTheaterFacade homeTheater =
                new HomeTheaterFacade(tv, sound, dvd);

        // Start movie
        homeTheater.watchMovie("Avengers");

        System.out.println("------------------");

        // Stop movie
        homeTheater.stopMovie();
    }
}
