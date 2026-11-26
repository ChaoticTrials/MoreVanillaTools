package de.melanx.MoreVanillaTools.util;

import de.melanx.MoreVanillaTools.MoreVanillaTools;
import de.melanx.MoreVanillaTools.items.*;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.FuelValues;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.Nullable;
import org.moddingx.libx.annotation.registration.RegisterClass;
import org.moddingx.libx.base.ItemBase;

import javax.annotation.Nonnull;
import java.util.List;

@RegisterClass(registry = "ITEM")
public class ModItems {

    @SuppressWarnings("ConstantConditions")
    public static final Item boneSword = new SwordBase(new Item.Properties().sword(ToolMaterials.BONE, 0, -2.2f));
    public static final Item boneShovel = new ShovelBase(ToolMaterials.BONE, new Item.Properties(), -3.0f, -2.8f);
    public static final Item bonePickaxe = new PickaxeBase(ToolMaterials.BONE, new Item.Properties(), -0.5f, -2.6f);
    public static final Item boneAxe = new AxeBase(ToolMaterials.BONE, new Item.Properties(), 2.5f, -3.0f);
    public static final Item boneHoe = new HoeBase(ToolMaterials.BONE, new Item.Properties(), -3.5f, -2.8f);
    public static final Item boneKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item boneKnife = new KnifeBase(ToolMaterials.BONE, new Item.Properties(), -1.0f, -2.0f);

    public static final Item coalSword = new SwordBase(new Item.Properties().sword(ToolMaterials.COAL, 0, -2.2f));
    public static final Item coalShovel = new ShovelBase(ToolMaterials.COAL, new Item.Properties(), -1.0f, -2.8f);
    public static final Item coalPickaxe = new PickaxeBase(ToolMaterials.COAL, new Item.Properties(), 1.5f, -2.6f);
    public static final Item coalAxe = new AxeBase(ToolMaterials.COAL, new Item.Properties(), 4.0f, -3.0f);
    public static final Item coalHoe = new HoeBase(ToolMaterials.COAL, new Item.Properties(), -2.5f, -2.8f);
    public static final Item coalKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item coalKnife = new KnifeBase(ToolMaterials.COAL, new Item.Properties(), 1.0f, -2.0f);

    public static final Item emeraldSword = new SwordBase(new Item.Properties().sword(ToolMaterials.EMERALD, -2, -2.6f));
    public static final Item emeraldShovel = new ShovelBase(ToolMaterials.EMERALD, new Item.Properties(), -3.6f, -3.0f);
    public static final Item emeraldPickaxe = new PickaxeBase(ToolMaterials.EMERALD, new Item.Properties(), -4.2f, -2.9f);
    public static final Item emeraldAxe = new AxeBase(ToolMaterials.EMERALD, new Item.Properties(), 1.0f, -3.0f);
    public static final Item emeraldHoe = new HoeBase(ToolMaterials.EMERALD, new Item.Properties(), -7.2f, -1.0f);
    public static final Item emeraldKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item emeraldKnife = new KnifeBase(ToolMaterials.EMERALD, new Item.Properties(), -4.7f, -2.0f);

    public static final Item enderSword = new SwordBase(new Item.Properties().sword(ToolMaterials.ENDER, -2, -2.8f));
    public static final Item enderShovel = new ShovelBase(ToolMaterials.ENDER, new Item.Properties(), -3.0f, -3.2f);
    public static final Item enderPickaxe = new PickaxeBase(ToolMaterials.ENDER, new Item.Properties(), -3.5f, -3.0f);
    public static final Item enderAxe = new AxeBase(ToolMaterials.ENDER, new Item.Properties(), -2.5f, -3.4f);
    public static final Item enderHoe = new HoeBase(ToolMaterials.ENDER, new Item.Properties(), -6.3f, -1.0f);
    public static final Item enderKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item enderKnife = new KnifeBase(ToolMaterials.ENDER, new Item.Properties(), -4.0f, -2.0f);

    public static final Item fierySword = new SwordBase(new Item.Properties().sword(ToolMaterials.FIERY, -2, -2.5f));
    public static final Item fieryShovel = new ShovelBase(ToolMaterials.FIERY, new Item.Properties(), -2.5f, -3.0f);
    public static final Item fieryPickaxe = new PickaxeBase(ToolMaterials.FIERY, new Item.Properties(), -3.0f, -2.8f);
    public static final Item fieryAxe = new AxeBase(ToolMaterials.FIERY, new Item.Properties(), -2.0f, -3.2f);
    public static final Item fieryHoe = new HoeBase(ToolMaterials.FIERY, new Item.Properties(), -6.0f, -1.0f);
    public static final Item fieryKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item fieryKnife = new KnifeBase(ToolMaterials.FIERY, new Item.Properties(), -3.5f, -2.0f);

    public static final Item glowstoneSword = new SwordBase(new Item.Properties().sword(ToolMaterials.GLOWSTONE, -3, -1.5f));
    public static final Item glowstoneShovel = new ShovelBase(ToolMaterials.GLOWSTONE, new Item.Properties(), -1.5f, -2.0f);
    public static final Item glowstonePickaxe = new PickaxeBase(ToolMaterials.GLOWSTONE, new Item.Properties(), -2.0f, -1.8f);
    public static final Item glowstoneAxe = new AxeBase(ToolMaterials.GLOWSTONE, new Item.Properties(), -1.0f, -2.2f);
    public static final Item glowstoneHoe = new HoeBase(ToolMaterials.GLOWSTONE, new Item.Properties(), -5.0f, 0.0f);
    public static final Item glowstoneKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item glowstoneKnife = new KnifeBase(ToolMaterials.GLOWSTONE, new Item.Properties(), -2.5f, -2.0f);

    public static final Item lapisSword = new SwordBase(new Item.Properties().sword(ToolMaterials.LAPIS, 1, -2.4f));
    public static final Item lapisShovel = new ShovelBase(ToolMaterials.LAPIS, new Item.Properties(), -0.5f, -3.0f);
    public static final Item lapisPickaxe = new PickaxeBase(ToolMaterials.LAPIS, new Item.Properties(), -1.0f, -2.8f);
    public static final Item lapisAxe = new AxeBase(ToolMaterials.LAPIS, new Item.Properties(), 5.0f, -3.2f);
    public static final Item lapisHoe = new HoeBase(ToolMaterials.LAPIS, new Item.Properties(), -3.0f, -2.0f);
    public static final Item lapisKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item lapisKnife = new KnifeBase(ToolMaterials.LAPIS, new Item.Properties(), -1.5f, -2.0f);

    public static final Item netherSword = new SwordBase(new Item.Properties().sword(ToolMaterials.NETHER, 1, -2.6f));
    public static final Item netherShovel = new ShovelBase(ToolMaterials.NETHER, new Item.Properties(), -1.0f, -3.2f);
    public static final Item netherPickaxe = new PickaxeBase(ToolMaterials.NETHER, new Item.Properties(), -1.5f, -3.0f);
    public static final Item netherAxe = new AxeBase(ToolMaterials.NETHER, new Item.Properties(), 4.5f, -3.4f);
    public static final Item netherHoe = new HoeBase(ToolMaterials.NETHER, new Item.Properties(), -2.5f, -2.2f);
    public static final Item netherKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item netherKnife = new KnifeBase(ToolMaterials.NETHER, new Item.Properties(), -2.0f, -2.0f);

    public static final Item obsidianSword = new SwordBase(new Item.Properties().sword(ToolMaterials.OBSIDIAN, -2, -3.5f));
    public static final Item obsidianShovel = new ShovelBase(ToolMaterials.OBSIDIAN, new Item.Properties(), -5.5f, -3.4f);
    public static final Item obsidianPickaxe = new PickaxeBase(ModItems.obsidianProperties(BlockTags.MINEABLE_WITH_PICKAXE, -5.0f, -3.0f, 0));
    public static final Item obsidianAxe = new AxeBase(ToolMaterials.OBSIDIAN, new Item.Properties(), 1.0f, -3.8f);
    public static final Item obsidianHoe = new HoeBase(ToolMaterials.OBSIDIAN, new Item.Properties(), -6.5f, -2.8f);
    public static final Item obsidianKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item obsidianKnife = new KnifeBase(ToolMaterials.OBSIDIAN, new Item.Properties(), -5.5f, -2.0f);

    public static final Item paperSword = new SwordBase(new Item.Properties().sword(ToolMaterials.PAPER, 1, -2.6f));
    public static final Item paperShovel = new ShovelBase(ToolMaterials.PAPER, new Item.Properties(), 0.0f, -3.0f);
    public static final Item paperPickaxe = new PickaxeBase(ToolMaterials.PAPER, new Item.Properties(), 0.5f, -2.8f);
    public static final Item paperAxe = new AxeBase(ToolMaterials.PAPER, new Item.Properties(), 2.0f, -3.2f);
    public static final Item paperHoe = new HoeBase(ToolMaterials.PAPER, new Item.Properties(), -0.5f, -2.6f);
    public static final Item paperKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item paperKnife = new KnifeBase(ToolMaterials.PAPER, new Item.Properties(), 0.0f, -2.0f);

    public static final Item prismarineSword = new SwordBase(new Item.Properties().sword(ToolMaterials.PRISMARINE, -2, -2.4f));
    public static final Item prismarineShovel = new ShovelBase(ToolMaterials.PRISMARINE, new Item.Properties(), -3.5f, -3.0f);
    public static final Item prismarinePickaxe = new PickaxeBase(ToolMaterials.PRISMARINE, new Item.Properties(), -4.0f, -2.8f);
    public static final Item prismarineAxe = new AxeBase(ToolMaterials.PRISMARINE, new Item.Properties(), 2.0f, -3.2f);
    public static final Item prismarineHoe = new HoeBase(ToolMaterials.PRISMARINE, new Item.Properties(), -6.0f, -2.0f);
    public static final Item prismarineKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item prismarineKnife = new KnifeBase(ToolMaterials.PRISMARINE, new Item.Properties(), -4.5f, -2.0f);

    public static final Item quartzSword = new SwordBase(new Item.Properties().sword(ToolMaterials.QUARTZ, -1, -2.2f));
    public static final Item quartzShovel = new ShovelBase(ToolMaterials.QUARTZ, new Item.Properties(), -3.5f, -2.8f);
    public static final Item quartzPickaxe = new PickaxeBase(ToolMaterials.QUARTZ, new Item.Properties(), -4.0f, -2.6f);
    public static final Item quartzAxe = new AxeBase(ToolMaterials.QUARTZ, new Item.Properties(), 2.0f, -3.0f);
    public static final Item quartzHoe = new HoeBase(ToolMaterials.QUARTZ, new Item.Properties(), -6.0f, -1.8f);
    public static final Item quartzKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item quartzKnife = new KnifeBase(ToolMaterials.QUARTZ, new Item.Properties(), -4.5f, -2.0f);

    public static final Item redstoneSword = new SwordBase(new Item.Properties().sword(ToolMaterials.REDSTONE, 1, -2.4f));
    public static final Item redstoneShovel = new ShovelBase(ToolMaterials.REDSTONE, new Item.Properties(), -0.5f, -3.0f);
    public static final Item redstonePickaxe = new PickaxeBase(ToolMaterials.REDSTONE, new Item.Properties(), -1.0f, -2.8f);
    public static final Item redstoneAxe = new AxeBase(ToolMaterials.REDSTONE, new Item.Properties(), 5.0f, -3.2f);
    public static final Item redstoneHoe = new HoeBase(ToolMaterials.REDSTONE, new Item.Properties(), -3.0f, -2.0f);
    public static final Item redstoneKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item redstoneKnife = new KnifeBase(ToolMaterials.REDSTONE, new Item.Properties(), -1.5f, -2.0f);

    public static final Item slimeSword = new SwordBase(new Item.Properties().sword(ToolMaterials.SLIME, -4, -0.6f));
    public static final Item slimeShovel = new ShovelBase(ToolMaterials.SLIME, new Item.Properties(), -5.5f, -1.0f);
    public static final Item slimePickaxe = new PickaxeBase(ToolMaterials.SLIME, new Item.Properties(), -6.0f, -0.8f);
    public static final Item slimeAxe = new AxeBase(ToolMaterials.SLIME, new Item.Properties(), -1.0f, -1.4f);
    public static final Item slimeHoe = new HoeBase(ToolMaterials.SLIME, new Item.Properties(), -7.0f, 0.0f);
    public static final Item slimeKnife = new KnifeBase(MoreVanillaTools.getInstance(), new Item.Properties());
//    public static final Item slimeKnife = new KnifeBase(ToolMaterials.SLIME, new Item.Properties(), -6.5f, -1.0f);

    public static final Item coalBriquette = new ItemBase(MoreVanillaTools.getInstance(), new Item.Properties()) {

        @Override
        public int getBurnTime(@Nonnull ItemStack itemStack, @Nullable RecipeType<?> recipeType, @Nonnull FuelValues fuelValues) {
            return 1600 * 4;
        }
    };
    public static final Item obsidianShard = new ItemBase(MoreVanillaTools.getInstance(), new Item.Properties());

    private static Item.Properties obsidianProperties(TagKey<Block> minesEfficiently, float attackDamageBaseline, float attackSpeedBaseline, float disableBlockingSeconds) {
        HolderGetter<Block> registrationLookup = BuiltInRegistries.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK);
        Item.Properties properties = new Item.Properties()
                .durability(ToolMaterials.OBSIDIAN.durability())
                .repairable(ToolMaterials.OBSIDIAN.repairItems())
                .enchantable(ToolMaterials.OBSIDIAN.enchantmentValue());

        return properties
                .component(
                        DataComponents.TOOL,
                        new Tool(
                                List.of(
                                        Tool.Rule.minesAndDrops(registrationLookup.getOrThrow(Tags.Blocks.OBSIDIANS), 15),
                                        Tool.Rule.deniesDrops(registrationLookup.getOrThrow(ToolMaterials.OBSIDIAN.incorrectBlocksForDrops())),
                                        Tool.Rule.minesAndDrops(registrationLookup.getOrThrow(minesEfficiently), ToolMaterials.OBSIDIAN.speed())
                                ),
                                1.0F,
                                1,
                                true
                        )
                )
                .attributes(ToolMaterials.OBSIDIAN.createToolAttributes(attackDamageBaseline, attackSpeedBaseline))
                .component(DataComponents.WEAPON, new Weapon(2, disableBlockingSeconds));
    }
}
