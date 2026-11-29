package com.tushar.structural.pattern.flyweight;

public class FlyweightTest {
    static void main(String[] args) {

        Tree tree1 = TreeFactory.getTree(
                "Oak", "Green", "OakTexture"
        );

        tree1.display(10, 20);


        Tree tree2 = TreeFactory.getTree(
                "Oak", "Green", "OakTexture"
        );

        tree2.display(30, 40);


        Tree tree3 = TreeFactory.getTree(
                "Oak", "Green", "OakTexture"
        );

        tree3.display(50, 60);
    }
}