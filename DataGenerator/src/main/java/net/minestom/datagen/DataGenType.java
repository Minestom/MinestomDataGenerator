package net.minestom.datagen;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.clock.ClockTimeMarkers;
import net.minestom.generators.*;
import net.minestom.generators.loot_tables.BlockLootTableGenerator;
import net.minestom.generators.loot_tables.ChestLootTableGenerator;
import net.minestom.generators.loot_tables.EntityLootTableGenerator;
import net.minestom.generators.loot_tables.GameplayLootTableGenerator;

public enum DataGenType {
    CONSTANTS("constants", new MinecraftConstantGenerator()),
    // Tags are specified as a special case in datagen

    // Codegen only

    COMMAND_ARGUMENTS("command_arguments", new GenericRegistryArrayGenerator<>(BuiltInRegistries.COMMAND_ARGUMENT_TYPE)),
    CONSUME_EFFECT("consume_effects", new GenericRegistryArrayGenerator<>(BuiltInRegistries.CONSUME_EFFECT_TYPE)),
    CUSTOM_STATISTICS("custom_stat", new CustomStatisticGenerator()),
    ARMOR_TYPES("armor_types", new ArmorTypeGenerator()),
    ARMOR_MATERIALS("armor_materials", new ArmorMaterialGenerator()),
    BLOCK_FAMILIES("block_families", new BlockFamilyGenerator()),
    COLOR_COLLECTIONS("color_collections", new ColorCollectionGenerator()),
    DYE_COLORS("dye_colors", new DyeColorGenerator()),
    MAP_COLORS("map_colors", new MapColorGenerator()),
    PARTICLES("particle_type", new ParticleGenerator()),
    TOOL_MATERIALS("tool_materials", new ToolMaterialGenerator()),
    WORLD_EVENTS("world_events", new WorldEventGenerator()),
    RECIPE_BOOK_CATEGORY("recipe_book_categories", new GenericRegistryArrayGenerator<>(BuiltInRegistries.RECIPE_BOOK_CATEGORY)),
    RECIPE_DISPLAY_TYPE("recipe_display_types", new GenericRegistryArrayGenerator<>(BuiltInRegistries.RECIPE_DISPLAY)),
    RECIPE_TYPE("recipe_types", new GenericRegistryArrayGenerator<>(BuiltInRegistries.RECIPE_TYPE)),
    SLOT_DISPLAY_TYPE("slot_display_types", new GenericRegistryArrayGenerator<>(BuiltInRegistries.SLOT_DISPLAY)),
    SOUND_SOURCES("sound_sources", new SoundSourceGenerator()),
    VILLAGER_TYPES("villager_types", new GenericRegistryArrayGenerator<>(BuiltInRegistries.VILLAGER_TYPE)),
    BLOCK_ENTITY_TYPES("block_entity_type", new GenericRegistryObjectGenerator<>(BuiltInRegistries.BLOCK_ENTITY_TYPE)),
    CLOCK_TIME_MARKERS("clock_time_marker", new ClockTimeMarkerGenerator()),
    GAME_RULES("game_rule", new GameRuleGenerator()),

    // Static registries

    ATTRIBUTES("attribute", new AttributeGenerator()),
    BLOCKS("block", new BlockGenerator()),
    ENTITIES("entity_type", new EntityGenerator()),
    FEATURE_FLAGS("feature_flag", new FeatureFlagGenerator()),
    FLUIDS("fluid", new FluidGenerator()),
    GAME_EVENTS("game_event", new GameEventGenerator()),
    MATERIALS("item", new MaterialGenerator()),
    MOB_EFFECTS("mob_effect", new MobEffectGenerator()),
    POTIONS("potion", new PotionGenerator()),
    SOUNDS("sound_event", new SoundGenerator()),
    VILLAGER_PROFESSIONS("villager_profession", new VillagerProfessionGenerator()),

    // Dynamic Registries

    BANNER_PATTERNS("banner_pattern", new GenericResourceGenerator("banner_pattern")),
    BIOMES("worldgen/biome", new GenericResourceGenerator("worldgen/biome")),
    BLOCK_SOUND_SETS("block_sound_set", new GenericResourceGenerator("block_sound_set")),
    BLOCK_STATE_PROVIDERS("worldgen/block_state_provider", new GenericResourceGenerator("worldgen/block_state_provider")),
    BLOCK_TRANSFORMERS("block_transformer", new GenericResourceGenerator("block_transformer")),
    CAT_VARIANTS("cat_variant", new GenericResourceGenerator("cat_variant")),
    CAT_SOUND_VARIANTS("cat_sound_variant", new GenericResourceGenerator("cat_sound_variant")),
    CHAT_TYPES("chat_type", new GenericResourceGenerator("chat_type")),
    CHICKEN_VARIANTS("chicken_variant", new GenericResourceGenerator("chicken_variant")),
    CHICKEN_SOUND_VARIANTS("chicken_sound_variant", new GenericResourceGenerator("chicken_sound_variant")),
    COW_VARIANTS("cow_variant", new GenericResourceGenerator("cow_variant")),
    COW_SOUND_VARIANTS("cow_sound_variant", new GenericResourceGenerator("cow_sound_variant")),
    DAMAGE_TYPES("damage_type", new GenericResourceGenerator("damage_type")),
    DECORATED_POT_PATTERNS("decorated_pot_pattern", new GenericResourceGenerator("decorated_pot_pattern")),
    DIALOGS("dialog", new GenericResourceGenerator("dialog")),
    DIMENSION_TYPES("dimension_type", new GenericResourceGenerator("dimension_type")),
    DISPENSE_BEHAVIORS("dispense_behavior", new GenericResourceGenerator("dispense_behavior")),
    ENCHANTMENTS("enchantment", new GenericResourceGenerator("enchantment")),
    FROG_VARIANTS("frog_variant", new GenericResourceGenerator("frog_variant")),
    JUKEBOX_SONGS("jukebox_song", new GenericResourceGenerator("jukebox_song")),
    INSTRUMENTS("instrument", new GenericResourceGenerator("instrument")),
    PAINTING_VARIANTS("painting_variant", new GenericResourceGenerator("painting_variant")),
    PIG_VARIANTS("pig_variant", new GenericResourceGenerator("pig_variant")),
    PIG_SOUND_VARIANTS("pig_sound_variant", new GenericResourceGenerator("pig_sound_variant")),
    PREDICATES("predicate", new GeneratedResourceGenerator("predicate")),
    SULFUR_CUBE_ARCHETYPE("sulfur_cube_archetype", new GenericResourceGenerator("sulfur_cube_archetype")),
    TIMELINE("timeline", new GenericResourceGenerator("timeline")),
    TRIM_MATERIALS("trim_material", new GenericResourceGenerator("trim_material")),
    TRIM_PATTERNS("trim_pattern", new GenericResourceGenerator("trim_pattern")),
    WOLF_VARIANTS("wolf_variant", new GenericResourceGenerator("wolf_variant")),
    WOLF_SOUND_VARIANTS("wolf_sound_variant", new GenericResourceGenerator("wolf_sound_variant")),
    ZOMBIE_NAUTILUS_VARIANTS("zombie_nautilus_variant", new GenericResourceGenerator("zombie_nautilus_variant")),
    WORLD_CLOCKS("world_clock", new GenericResourceGenerator("world_clock")),

    // Loot tables (only included for legacy reasons, Minestom doesn't use them)

    BLOCK_LOOT_TABLES("loot_tables/block_loot_tables", new BlockLootTableGenerator()),
    CHEST_LOOT_TABLES("loot_tables/chest_loot_tables", new ChestLootTableGenerator()),
    ENTITY_LOOT_TABLES("loot_tables/entity_loot_tables", new EntityLootTableGenerator()),
    GAMEPLAY_LOOT_TABLES("loot_tables/gameplay_loot_tables", new GameplayLootTableGenerator());

    private final String fileName;
    private final DataGenerator generator;

    DataGenType(String fileName, DataGenerator generator) {
        this.fileName = fileName;
        this.generator = generator;
    }

    public String getFileName() {
        return fileName;
    }

    public DataGenerator getGenerator() {
        return generator;
    }
}
