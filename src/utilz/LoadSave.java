
package utilz;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

import javax.imageio.ImageIO;

public class LoadSave {

    public static final String PLAYER_ATLAS = "player_sprites.png";
    public static final String LEVEL_ATLAS = "outside_sprites.png";
    public static final String MENU_BUTTONS = "button_atlas.png";
    public static final String MENU_BACKGROUND = "menu_background.png";
    public static final String PAUSE_BACKGROUND = "pause_menu.png";
    public static final String SOUND_BUTTONS = "sound_button.png";
    public static final String URM_BUTTONS = "urm_buttons.png";
    public static final String VOLUME_BUTTONS = "volume_buttons.png";
    public static final String MENU_BACKGROUND_IMG = "background_menu.png";
    public static final String PLAYING_BG_IMG = "playing_bg_img.png";
    public static final String BIG_CLOUDS = "big_clouds.png";
    public static final String SMALL_CLOUDS = "small_clouds.png";
    public static final String CRABBY_SPRITE = "crabby_sprite.png";
    public static final String STATUS_BAR = "health_power_bar.png";
    public static final String COMPLETED_IMG = "completed_sprite.png";
    public static final String POTION_ATLAS = "potions_sprites.png";
    public static final String CONTAINER_ATLAS = "objects_sprites.png";
    public static final String TRAP_ATLAS = "trap_atlas.png";
    public static final String CANNON_ATLAS = "cannon_atlas.png";
    public static final String CANNON_BALL = "ball.png";
    public static final String DEATH_SCREEN = "death_screen.png";
    public static final String OPTIONS_MENU = "options_background.png";
    public static final String PINKSTAR_ATLAS = "pinkstar_atlas.png";
    public static final String QUESTION_ATLAS = "question_atlas.png";
    public static final String EXCLAMATION_ATLAS = "exclamation_atlas.png";
    public static final String SHARK_ATLAS = "shark_atlas.png";
    public static final String CREDITS = "credits.png";
    public static final String GRASS_ATLAS = "grass_atlas.png";
    public static final String TREE_ONE_ATLAS = "tree_one_atlas.png";
    public static final String TREE_TWO_ATLAS = "tree_two_atlas.png";
    public static final String GAME_COMPLETED = "game_completed.png";
    public static final String RAIN_PARTICLE = "rain_particle.png";
    public static final String WATER_TOP = "water_atlas_animation.png";
    public static final String WATER_BOTTOM = "water.png";
    public static final String SHIP = "ship.png";


    // Loads an image from the res folder.
    public static BufferedImage GetSpriteAtlas(String fileName) {

        File file = new File("res", fileName);

        if (!file.exists()) {
            throw new RuntimeException(
                "Image not found: " + file.getAbsolutePath()
            );
        }

        try {
            BufferedImage image = ImageIO.read(file);

            if (image == null) {
                throw new RuntimeException(
                    "Invalid image file: " + fileName
                );
            }

            return image;

        } catch (IOException e) {
            throw new RuntimeException(
                "Failed to load image: " + fileName, e
            );
        }
    }


    // Loads all level images from res/lvls in numerical order.
    public static BufferedImage[] GetAllLevels() {

        File folder = new File("res/lvls");

        if (!folder.exists() || !folder.isDirectory()) {
            throw new RuntimeException(
                "Levels folder not found: " + folder.getAbsolutePath()
            );
        }

        File[] files = folder.listFiles((dir, name) ->
            name.matches("\\d+\\.png")
        );

        if (files == null || files.length == 0) {
            throw new RuntimeException(
                "No level images found in res/lvls!"
            );
        }

        // Sort levels numerically (1.png, 2.png, 3.png...)
        Arrays.sort(files, (a, b) -> {
            int numberA = Integer.parseInt(
                a.getName().replace(".png", "")
            );

            int numberB = Integer.parseInt(
                b.getName().replace(".png", "")
            );

            return Integer.compare(numberA, numberB);
        });

        BufferedImage[] images = new BufferedImage[files.length];

        // Read each level image.
        for (int i = 0; i < files.length; i++) {
            try {
                images[i] = ImageIO.read(files[i]);

                if (images[i] == null) {
                    throw new RuntimeException(
                        "Invalid level image: " + files[i].getName()
                    );
                }

            } catch (IOException e) {
                throw new RuntimeException(
                    "Failed to load level: " + files[i].getName(), e
                );
            }
        }

        return images;
    }
}
