package wraith.colormeoutlines;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

@Environment(EnvType.CLIENT)
public class ModConfig implements IColorMeOutlinesConfig {

    private static ModConfig INSTANCE = null;

    private int red = 0;
    private int green = 0;
    private int blue = 0;
    private int alpha = 102;
    private int width = 5;

    private ModConfig() {}

    public static ModConfig getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new ModConfig();
        }
        return INSTANCE;
    }

    private static final java.nio.file.Path FILE = net.fabricmc.loader.api.FabricLoader.getInstance()
        .getConfigDir().resolve("colormeoutlines.json");

    public void save() {
        try {
            java.nio.file.Files.createDirectories(FILE.getParent());
            java.nio.file.Files.writeString(FILE, new com.google.gson.GsonBuilder().setPrettyPrinting().create().toJson(this));
        } catch (IOException e) {
            ColorMeOutlinesClient.LOGGER.error("Unable to write outline settings", e);
        }
    }

    public void load() {
        if (!java.nio.file.Files.exists(FILE)) {
            save();
            return;
        }
        try {
            read(java.nio.file.Files.readString(FILE));
        } catch (IOException | RuntimeException e) {
            ColorMeOutlinesClient.LOGGER.warn("Cannot read outline settings. Keeping previous values.", e);
        }
    }

    void read(String text) {
        JsonObject obj = JsonParser.parseString(text).getAsJsonObject();
        int r = channel(obj,"red",0), g = channel(obj,"green",0), b = channel(obj,"blue",0);
        int a = channel(obj,"alpha",102);
        int w = Math.clamp(channel(obj,"width",5),1,20);
        red=r; green=g; blue=b; alpha=a; width=w;
    }

    private static int channel(JsonObject obj,String key,int fallback) {
        return obj.has(key) ? Math.clamp(obj.get(key).getAsLong(),0,255) : fallback;
    }

    @Override
    public int getRed() {
        return this.red;
    }

    @Override
    public int getGreen() {
        return this.green;
    }

    @Override
    public int getBlue() {
        return this.blue;
    }

    @Override
    public int getAlpha() {
        return this.alpha;
    }

    @Override
    public int getWidth() {
        return this.width;
    }

}
