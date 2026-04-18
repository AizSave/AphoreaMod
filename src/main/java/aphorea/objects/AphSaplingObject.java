package aphorea.objects;

import necesse.level.gameObject.SaplingObject;

import java.awt.*;

public class AphSaplingObject extends SaplingObject {

    public AphSaplingObject(String textureName, Color mapColor, String resultObjectStringID, int minGrowTimeInSeconds, int maxGrowTimeInSeconds, boolean addAnySaplingIngredient, String... additionalValidTiles) {
        super(textureName, mapColor, resultObjectStringID, minGrowTimeInSeconds, maxGrowTimeInSeconds, addAnySaplingIngredient, additionalValidTiles);
    }

    public AphSaplingObject(String textureName, Color mapColor, String resultObjectStringID, int minGrowTimeInSeconds, int maxGrowTimeInSeconds, boolean addAnySaplingIngredient, int lightLevel, float lightHue, float lightSat, String... additionalValidTiles) {
        super(textureName, mapColor, resultObjectStringID, minGrowTimeInSeconds, maxGrowTimeInSeconds, addAnySaplingIngredient, additionalValidTiles);
        this.lightLevel = lightLevel;
        this.lightHue = lightHue;
        this.lightSat = lightSat;
    }
}
