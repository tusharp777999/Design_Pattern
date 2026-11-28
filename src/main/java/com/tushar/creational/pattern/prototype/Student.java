package com.tushar.creational.pattern.prototype;

public class Student implements Cloneable {
    private String name;
    private int age;
    private String city;

    public Student(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    @Override
    protected Student clone() throws CloneNotSupportedException {
        try {
            return (Student) super.clone();
        } catch (CloneNotSupportedException exception) {
            throw new CloneNotSupportedException("Clone not supported.");
        }
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("City: " + city);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
