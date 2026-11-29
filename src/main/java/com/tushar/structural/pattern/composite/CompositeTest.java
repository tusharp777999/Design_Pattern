package com.tushar.structural.pattern.composite;

public class CompositeTest {
    public static void main(String[] args) {

        // Create individual files
        FileSystemComponent file1 =
                new FileItem("Java.txt", 100);

        FileSystemComponent file2 =
                new FileItem("Python.txt", 200);

        FileSystemComponent file3 =
                new FileItem("SpringBoot.txt", 300);


        // Create inner folder
        Folder documents = new Folder("Documents");

        documents.add(file2);
        documents.add(file3);


        // Create root folder
        Folder root = new Folder("Root");

        root.add(file1);
        root.add(documents);


        // Display folder structure
        root.showDetails();


        // Calculate total size
        System.out.println(
                "Total Folder Size: " + root.getSize() + " KB"
        );

    }
}