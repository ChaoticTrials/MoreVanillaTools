package de.melanx.MoreVanillaTools.items;

import de.melanx.MoreVanillaTools.config.ConfigurableMaterial;
import de.melanx.MoreVanillaTools.config.ModConfig;
import de.melanx.MoreVanillaTools.data.MoreTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.neoforged.neoforge.common.Tags;

public class ToolMaterials {

    public static final ToolMaterial BONE = ToolMaterials.createToolMaterial(ModConfig.ToolValues.bone, Tags.Items.BONES);
    public static final ToolMaterial COAL = ToolMaterials.createToolMaterial(ModConfig.ToolValues.coal, MoreTags.COAL_REPAIR_INGREDIENT);
    public static final ToolMaterial EMERALD = ToolMaterials.createToolMaterial(ModConfig.ToolValues.emerald, Tags.Items.GEMS_EMERALD);
    public static final ToolMaterial ENDER = ToolMaterials.createToolMaterial(ModConfig.ToolValues.ender, Tags.Items.ENDER_PEARLS);
    public static final ToolMaterial FIERY = ToolMaterials.createToolMaterial(ModConfig.ToolValues.fiery, MoreTags.MAGMA_REPAIR_INGREDIENT);
    public static final ToolMaterial GLOWSTONE = ToolMaterials.createToolMaterial(ModConfig.ToolValues.glowstone, Tags.Items.DUSTS_GLOWSTONE);
    public static final ToolMaterial LAPIS = ToolMaterials.createToolMaterial(ModConfig.ToolValues.lapis, Tags.Items.GEMS_LAPIS);
    public static final ToolMaterial NETHER = ToolMaterials.createToolMaterial(ModConfig.ToolValues.nether, MoreTags.NETHER_REPAIR_INGREDIENT);
    public static final ToolMaterial OBSIDIAN = ToolMaterials.createToolMaterial(ModConfig.ToolValues.obsidian, Tags.Items.OBSIDIANS_NORMAL);
    public static final ToolMaterial PAPER = ToolMaterials.createToolMaterial(ModConfig.ToolValues.paper, MoreTags.PAPER_REPAIR_INGREDIENT);
    public static final ToolMaterial PRISMARINE = ToolMaterials.createToolMaterial(ModConfig.ToolValues.prismarine, Tags.Items.GEMS_PRISMARINE);
    public static final ToolMaterial QUARTZ = ToolMaterials.createToolMaterial(ModConfig.ToolValues.quartz, Tags.Items.GEMS_QUARTZ);
    public static final ToolMaterial REDSTONE = ToolMaterials.createToolMaterial(ModConfig.ToolValues.redstone, Tags.Items.DUSTS_REDSTONE);
    public static final ToolMaterial SLIME = ToolMaterials.createToolMaterial(ModConfig.ToolValues.slime, Tags.Items.SLIME_BALLS);

    private static ToolMaterial createToolMaterial(ConfigurableMaterial material, TagKey<Item> repairItems) {
        return new ToolMaterial(material.incorrectBlockForDrops(), material.durability(), material.speed(), material.attackDamageBonus(), material.enchantmentValue(), repairItems);
    }
}
