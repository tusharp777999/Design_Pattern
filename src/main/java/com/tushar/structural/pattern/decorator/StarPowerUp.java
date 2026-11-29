package com.tushar.structural.pattern.decorator;

public class StarPowerUp extends CharacterDecorator {
    StarPowerUp(Character character) {
        super(character);
    }

    @Override
    public String getAbilities() {
        return character.getAbilities() + " with StarPowerUp";
    }
}
