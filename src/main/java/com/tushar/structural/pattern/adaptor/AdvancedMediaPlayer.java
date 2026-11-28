package com.tushar.structural.pattern.adaptor;
/**
 * This is the existing class whose interface is incompatible with our application.
 * It is also called as Adaptee class
 * */
public class AdvancedMediaPlayer {

    public void playMp4(String fileName) {
        System.out.println("Playing MP4: " + fileName);
    }

}
