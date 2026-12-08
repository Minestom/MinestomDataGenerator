package net.minestom.generators;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.util.CommonColors;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.level.material.MapColor;
import net.minestom.datagen.DataGenerator;

public final class DyeColorGenerator extends DataGenerator {
    @Override
    public JsonArray generate() {
        JsonArray dyeColors = new JsonArray();

        for (DyeColor dC : DyeColor.values()) {
            JsonObject dyeColor = new JsonObject();
            dyeColor.addProperty("id", dC.getId());
            dyeColor.addProperty("name", dC.name());
            dyeColor.addProperty("textureDiffuseColor", CommonColors.TEXTURE_TINT_COLORS.pick(dC) & 0xFFFFFF);
            dyeColor.addProperty("fireworkColor", FireworkExplosion.defaultFireworkTint(dC));
            dyeColor.addProperty("mapColorId", MapColor.DYE_TO_DEFAULT_COLOR.pick(dC).id);
            dyeColors.add(dyeColor);
        }
        return dyeColors;
    }

}
