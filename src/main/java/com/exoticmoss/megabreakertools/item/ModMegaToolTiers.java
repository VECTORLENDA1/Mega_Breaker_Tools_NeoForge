package com.exoticmoss.megabreakertools.item;

import com.exoticmoss.megabreakertools.util.ModTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModMegaToolTiers {
    public static final Tier IGNITHRA = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_IGNITHRA_TOOL,
            600, 4f, 0f, 15, () -> Ingredient.of(ModTags.Items.IGNITHRA_REPAIR));

    public static final Tier ASTRALITE = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_ASTRALITE_TOOL,
            1200, 6f, 0f, 18, () -> Ingredient.of(ModTags.Items.ASTRALITE_REPAIR));

    public static final Tier NEXALITE = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_NEXALITE_TOOL,
            1800, 8f, 0f, 20, () -> Ingredient.of(ModTags.Items.NEXALITE_REPAIR));

    public static final Tier ZENITHRA = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_ZENITHRA_TOOL,
            2400, 10f, 0f, 23, () -> Ingredient.of(ModTags.Items.ZENITHRA_REPAIR));

    public static final Tier CELESTINE = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_CELESTINE_TOOL,
            3000, 12f, 0f, 25, () -> Ingredient.of(ModTags.Items.CELESTINE_REPAIR));

    public static final Tier OBSCURITE = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_OBSCURITE_TOOL,
            5000, 14f, 0f, 30, () -> Ingredient.of(ModTags.Items.OBSCURITE_REPAIR));
}
