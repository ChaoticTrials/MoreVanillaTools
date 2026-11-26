package de.melanx.MoreVanillaTools.data;

import de.melanx.MoreVanillaTools.MoreVanillaTools;
import de.melanx.MoreVanillaTools.compat.FarmersDelightCompat;
import de.melanx.MoreVanillaTools.compat.LibCompat;
import de.melanx.MoreVanillaTools.items.*;
import de.melanx.MoreVanillaTools.util.ModItems;
import de.melanx.morevanillalib.data.ModTags;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import org.moddingx.libx.datagen.DatagenContext;
import org.moddingx.libx.datagen.provider.tags.CommonTagsProviderBase;

public class MoreTags extends CommonTagsProviderBase {

    // copy for using without lib
    public static final TagKey<Item> SLIME_TOOLS = ItemTags.create(Identifier.fromNamespaceAndPath(LibCompat.MODID, "tools/slime"));

    public static final TagKey<Item> KNIVES = ItemTags.create(FarmersDelightCompat.id("tools/knives"));
    public static final TagKey<Item> COMMON_KNIVES = ItemTags.create(Identifier.fromNamespaceAndPath("c", "tools/knife"));

    public static final TagKey<Item> COAL_REPAIR_INGREDIENT = ItemTags.create(MoreVanillaTools.getInstance().id("coal_repair_ingredient"));
    public static final TagKey<Item> MAGMA_REPAIR_INGREDIENT = ItemTags.create(MoreVanillaTools.getInstance().id("magma_repair_ingredient"));
    public static final TagKey<Item> NETHER_REPAIR_INGREDIENT = ItemTags.create(MoreVanillaTools.getInstance().id("nether_repair_ingredient"));
    public static final TagKey<Item> PAPER_REPAIR_INGREDIENT = ItemTags.create(MoreVanillaTools.getInstance().id("paper_repair_ingredient"));

    public MoreTags(DatagenContext context) {
        super(context);
    }

    @Override
    public void setup() {
        this.item(Tags.Items.TOOLS).addTag(COMMON_KNIVES);

        this.item(ModTags.Items.BONE_TOOLS)
                .add(ModItems.boneSword)
                .add(ModItems.boneShovel)
                .add(ModItems.bonePickaxe)
                .add(ModItems.boneAxe)
                .add(ModItems.boneHoe);
        this.item(ModTags.Items.COAL_TOOLS)
                .add(ModItems.coalSword)
                .add(ModItems.coalShovel)
                .add(ModItems.coalPickaxe)
                .add(ModItems.coalAxe)
                .add(ModItems.coalHoe);
        this.item(ModTags.Items.EMERALD_TOOLS)
                .add(ModItems.emeraldSword)
                .add(ModItems.emeraldShovel)
                .add(ModItems.emeraldPickaxe)
                .add(ModItems.emeraldAxe)
                .add(ModItems.emeraldHoe);
        this.item(ModTags.Items.ENDER_TOOLS)
                .add(ModItems.enderSword)
                .add(ModItems.enderShovel)
                .add(ModItems.enderPickaxe)
                .add(ModItems.enderAxe)
                .add(ModItems.enderHoe);
        this.item(ModTags.Items.FIERY_TOOLS)
                .add(ModItems.fierySword)
                .add(ModItems.fieryShovel)
                .add(ModItems.fieryPickaxe)
                .add(ModItems.fieryAxe)
                .add(ModItems.fieryHoe);
        this.item(ModTags.Items.GLOWSTONE_TOOLS)
                .add(ModItems.glowstoneSword)
                .add(ModItems.glowstoneShovel)
                .add(ModItems.glowstonePickaxe)
                .add(ModItems.glowstoneAxe)
                .add(ModItems.glowstoneHoe);
        this.item(ModTags.Items.LAPIS_TOOLS)
                .add(ModItems.lapisSword)
                .add(ModItems.lapisShovel)
                .add(ModItems.lapisPickaxe)
                .add(ModItems.lapisAxe)
                .add(ModItems.lapisHoe);
        this.item(ModTags.Items.NETHER_TOOLS)
                .add(ModItems.netherSword)
                .add(ModItems.netherShovel)
                .add(ModItems.netherPickaxe)
                .add(ModItems.netherAxe)
                .add(ModItems.netherHoe);
        this.item(ModTags.Items.OBSIDIAN_TOOLS)
                .add(ModItems.obsidianSword)
                .add(ModItems.obsidianShovel)
                .add(ModItems.obsidianPickaxe)
                .add(ModItems.obsidianAxe)
                .add(ModItems.obsidianHoe);
        this.item(ModTags.Items.PAPER_TOOLS)
                .add(ModItems.paperSword)
                .add(ModItems.paperShovel)
                .add(ModItems.paperPickaxe)
                .add(ModItems.paperAxe)
                .add(ModItems.paperHoe);
        this.item(ModTags.Items.PRISMARINE_TOOLS)
                .add(ModItems.prismarineSword)
                .add(ModItems.prismarineShovel)
                .add(ModItems.prismarinePickaxe)
                .add(ModItems.prismarineAxe)
                .add(ModItems.prismarineHoe);
        this.item(ModTags.Items.QUARTZ_TOOLS)
                .add(ModItems.quartzSword)
                .add(ModItems.quartzShovel)
                .add(ModItems.quartzPickaxe)
                .add(ModItems.quartzAxe)
                .add(ModItems.quartzHoe);
        this.item(ModTags.Items.REDSTONE_TOOLS)
                .add(ModItems.redstoneSword)
                .add(ModItems.redstoneShovel)
                .add(ModItems.redstonePickaxe)
                .add(ModItems.redstoneAxe)
                .add(ModItems.redstoneHoe);
        this.item(ModTags.Items.SLIME_TOOLS)
                .add(ModItems.slimeSword)
                .add(ModItems.slimeShovel)
                .add(ModItems.slimePickaxe)
                .add(ModItems.slimeAxe)
                .add(ModItems.slimeHoe);

        this.item(MoreTags.COAL_REPAIR_INGREDIENT).add(Items.COAL);
        this.item(MoreTags.MAGMA_REPAIR_INGREDIENT).add(Items.MAGMA_BLOCK);
        this.item(MoreTags.NETHER_REPAIR_INGREDIENT).add(Items.NETHER_BRICKS);
        this.item(MoreTags.PAPER_REPAIR_INGREDIENT).add(Items.PAPER);
    }

    @Override
    public void defaultItemTags(Item toCheck) {
        TagAppender<Item, Item> swords = this.item(ItemTags.SWORDS);
        TagAppender<Item, Item> shovels = this.item(ItemTags.SHOVELS);
        TagAppender<Item, Item> pickaxes = this.item(ItemTags.PICKAXES);
        TagAppender<Item, Item> axes = this.item(ItemTags.AXES);
        TagAppender<Item, Item> hoes = this.item(ItemTags.HOES);

        if (toCheck instanceof SwordBase) {
            swords.add(toCheck);
        }

        if (toCheck instanceof ShovelBase) {
            shovels.add(toCheck);
        }

        if (toCheck instanceof PickaxeBase) {
            pickaxes.add(toCheck);
        }

        if (toCheck instanceof AxeBase) {
            axes.add(toCheck);
        }

        if (toCheck instanceof HoeBase) {
            hoes.add(toCheck);
        }

        if (toCheck instanceof KnifeBase) {
            this.item(KNIVES).add(toCheck);
            this.item(COMMON_KNIVES).add(toCheck);
        }
    }
}
