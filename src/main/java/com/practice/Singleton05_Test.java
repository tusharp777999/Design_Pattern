package com.practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Singleton05_Test {
    private static void doSerialize(Singleton05_Basic singleton05Basic){
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("data.ser"));
            objectOutputStream.writeObject(singleton05Basic);
            objectOutputStream.flush();
            objectOutputStream.close();
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    private static Singleton05_Basic doDeserialize(){
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("data.ser"));
            return (Singleton05_Basic) objectInputStream.readObject();
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    static void main() {
        Singleton05_Basic singleton05Basic = Singleton05_Basic.getInstance();
        doSerialize(singleton05Basic);

        Singleton05_Basic singleton05Basic1 = doDeserialize();
        System.out.println("singleton05Basic: " + singleton05Basic.hashCode());
        System.out.println("singleton05Basic1: " + singleton05Basic1.hashCode());
    }
}
