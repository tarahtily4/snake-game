package com.tarahtily4.snake.ui.assets;

public enum Sprite {
    HEAD("head.png"),
    BODY("body.png"),
    CORNER("corner.png"),
    TAIL("tail.png"),
    FOOD("food.png"),
    BONUS("bonus.png"),
    WALL("wall.png"),
    PORTAL("portal.png"),
    EMPTY("empty.png");

    private final String fileName;

    Sprite(String fileName) {
        this.fileName = fileName;
    }

    public String fileName() {
        return fileName;
    }
}