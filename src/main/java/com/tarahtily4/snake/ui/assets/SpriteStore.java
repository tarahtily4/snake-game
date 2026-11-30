package com.tarahtily4.snake.ui.assets;

import javafx.scene.image.Image;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.EnumMap;
import java.util.Map;

/** Loads every sprite once, when the game starts, and keeps it in memory. */
public final class SpriteStore {

    private final Map<Sprite, Image> images = new EnumMap<>(Sprite.class);

    public SpriteStore(int size) {

        for (Sprite sprite : Sprite.values()) {
            images.put(sprite, load(sprite, size));
        }

    }

    public Image get(Sprite sprite) {
        return images.get(sprite);
    }

    private Image load(Sprite sprite, int size) {

        String path = "/sprites/" + sprite.fileName();
        try (InputStream stream = SpriteStore.class.getResourceAsStream(path)) {

            if (stream == null) {
                throw new IllegalStateException("Sprite not found: " + path);
            }
            Image image = new Image(stream, size, size, false, true);
            if (image.isError()) {
                throw new IllegalStateException("Cannot read sprite: " + path, image.getException());
            }
            return image;

        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

    }

}