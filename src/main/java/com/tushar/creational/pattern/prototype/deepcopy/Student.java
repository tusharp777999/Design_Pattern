package com.tushar.creational.pattern.prototype.deepcopy;

public class Student {

    String name;
    Address address;

    Student(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public Student deepCopy() {

        return new Student(
                this.name,
                this.address.deepCopy()
        );
    }
}
