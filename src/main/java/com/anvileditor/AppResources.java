package com.anvileditor;

import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.URL;

public final class AppResources {

    private AppResources() {
    }

    public static void apply(Stage stage, Scene scene) {
        URL icon = AppResources.class.getResource("/com/anvileditor/ui/anvileditoricon.png");
        if (icon != null) {
            stage.getIcons().add(new Image(icon.toExternalForm()));
        }

        try (InputStream font = AppResources.class.getResourceAsStream("/fonts/MinecraftDefault-Regular.ttf")) {
            if (font != null) {
                Font.loadFont(font, 20);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Unable to load the Minecraft font", e);
        }

        URL stylesheet = AppResources.class.getResource("/styles.css");
        if (stylesheet != null) {
            scene.getStylesheets().add(stylesheet.toExternalForm());
        }
    }
}
