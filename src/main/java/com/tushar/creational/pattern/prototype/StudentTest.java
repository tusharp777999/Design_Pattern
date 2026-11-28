package com.tushar.creational.pattern.prototype;

public class StudentTest {
    static void main() throws CloneNotSupportedException {
        Student student01 = new Student("Tushar", 35, "Pune");
        System.out.println("Original Student data: ");
        student01.display();

        Student student02 = student01.clone();
        System.out.println("Cloned Student data: ");
        student02.display();

        System.out.println("Checking both objects are equal or not: ");
        System.out.println(student01 == student02);

        System.out.println("Changing only student02 object data: ");
        student02.setName("Shreya");
        student02.setAge(10);
        student02.display();
    }
}
