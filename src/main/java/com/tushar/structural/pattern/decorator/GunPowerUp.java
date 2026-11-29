package com.tushar.structural.pattern.decorator;

public class GunPowerUp extends CharacterDecorator {
    GunPowerUp(Character character) {
        super(character);
    }

    @Override
    public String getAbilities() {
        return character.getAbilities() + " with GunPowerUp";
    }
}
