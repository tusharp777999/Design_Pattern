package com.tushar.creational.pattern.prototype.deepcopy;

public class Address {

    String city;
    String state;

    Address(String city, String state) {
        this.city = city;
        this.state = state;
    }

    public Address deepCopy() {
        return new Address(this.city, this.state);
    }
}