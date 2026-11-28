package com.tushar.creational.pattern.prototype.deepcopy;

public class DeepCopyTest {

    public static void main(String[] args) {

        Address address =
                new Address("Pune", "Maharashtra");

        Student s1 =
                new Student("Rahul", address);

        Student s2 = s1.deepCopy();

        s2.address.city = "Mumbai";

        System.out.println(s1.address.city);
        System.out.println(s2.address.city);

        System.out.println(s1 == s2);
        System.out.println(s1.address == s2.address);
    }
}