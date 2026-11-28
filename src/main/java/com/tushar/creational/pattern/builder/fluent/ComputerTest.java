package com.tushar.creational.pattern.builder.fluent;

public class ComputerTest {
    static void main() {
        Computer computer = new Computer.Builder().processor("Intel")
                .ram(16)
                .storage(256)
                .build();
        System.out.println("Processor: " + computer.getProcessor());
        System.out.println("Ram: " + computer.getRam());
        System.out.println("Storage: " + computer.getStorage());
    }
}
