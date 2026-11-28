package com.tushar.creational.pattern.prototype.shallowcopy;

public class ShallowCopyTest {
    static void main(String[] args) {
        Address address =
                new Address("Pune", "Maharashtra");

        Student s1 =
                new Student("Rahul", address);

        Student s2 = s1.clone();

        System.out.println(s1.name);
        System.out.println(s2.name);

        System.out.println(s1 == s2);
        System.out.println(s1.address == s2.address);

        System.out.println("Verify the address class data by changing it: ");
        s2.address.city = "Mumbai";
        System.out.println(s1.address.city);
        System.out.println(s2.address.city);
        System.out.println(s1.address == s2.address);
    }
}
