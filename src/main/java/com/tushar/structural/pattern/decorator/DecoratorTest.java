package com.tushar.structural.pattern.decorator;

public class DecoratorTest {
    static void main() {
        Character marioCharacter = new Mario();
        System.out.println("Basic character: " + marioCharacter.getAbilities());

        marioCharacter = new HeightUp(marioCharacter);
        System.out.println("After HeightUp: " + marioCharacter.getAbilities());

        marioCharacter = new GunPowerUp(marioCharacter);
        System.out.println("After GunPowerUp: " + marioCharacter.getAbilities());

        marioCharacter = new StarPowerUp(marioCharacter);
        System.out.println("After StarPowerUp: " + marioCharacter.getAbilities());
    }
}
