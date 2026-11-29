package com.tushar.structural.pattern.decorator;

public abstract class CharacterDecorator implements Character {
    Character character;
    CharacterDecorator(Character character) {
        this.character = character;
    }
}
