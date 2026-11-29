package com.tushar.structural.pattern.decorator;

public class HeightUp extends CharacterDecorator {

    HeightUp(Character character) {
        super(character);
    }

    @Override
    public String getAbilities() {
        return character.getAbilities() + " with HeightUp";
    }
}
