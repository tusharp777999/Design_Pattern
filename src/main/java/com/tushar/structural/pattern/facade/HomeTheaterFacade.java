package com.tushar.structural.pattern.facade;

public class HomeTheaterFacade {

    private TV tv;
    private SoundSystem sound;
    private DVDPlayer dvd;

    public HomeTheaterFacade(
            TV tv,
            SoundSystem sound,
            DVDPlayer dvd) {

        this.tv = tv;
        this.sound = sound;
        this.dvd = dvd;
    }

    public void watchMovie(String movie) {

        System.out.println("Preparing home theater...");

        tv.turnOn();
        tv.setInput();

        sound.turnOn();
        sound.setVolume(20);

        dvd.turnOn();
        dvd.play(movie);
    }

    public void stopMovie() {

        System.out.println("Stopping home theater...");

        dvd.stop();
        dvd.turnOff();

        sound.turnOff();
        tv.turnOff();
    }
}
