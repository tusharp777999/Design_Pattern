package com.tushar.structural.pattern.composite;

public class FileItem implements FileSystemComponent {

    private String name;
    private int size;

    public FileItem(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public void showDetails() {

        System.out.println(
                "File: " + name + " Size: " + size + " KB"
        );

    }
}
