package de.melanx.MoreVanillaTools.compat;

import de.melanx.MoreVanillaTools.util.ModItems;
import de.melanx.morevanillalib.compat.JeiCompat;
import de.melanx.morevanillalib.config.FeatureConfig;
import de.melanx.morevanillalib.util.ComponentUtil;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.neoforged.fml.ModList;

import javax.annotation.Nonnull;
import java.util.function.Consumer;

public class LibCompat {

    public static final String MODID = "morevanillalib";

    public static void editHoverText(Item item, @Nonnull ItemStack stack, @Nonnull Item.TooltipContext context, @Nonnull TooltipDisplay tooltipComponents, @Nonnull Consumer<Component> tooltip, @Nonnull TooltipFlag tooltipFlag) {
        if (tooltipFlag.hasShiftDown()) {
            tooltip.accept(ComponentUtil.getTooltip("durability", stack.get(DataComponents.MAX_DAMAGE)).withStyle(ChatFormatting.GRAY));
            Item repairItem = stack.get(DataComponents.REPAIRABLE).items().get(0).value();
            tooltip.accept(ComponentUtil.getTooltip("repairing_item", repairItem.getName(repairItem.getDefaultInstance()).getString()).withStyle(ChatFormatting.GRAY));
        } else {
            tooltip.accept(ComponentUtil.getTooltip("more_information").withStyle(ChatFormatting.ITALIC, ChatFormatting.GRAY));
        }
    }

    public static void jei(IRecipeRegistration registration) {
        if (FeatureConfig.DoubleDrop.enabledAll) {
            if (FeatureConfig.DoubleDrop.coal.enabled()) {
                JeiCompat.addValueInfoPage(registration, ModItems.coalPickaxe, "coal_double_drop", FeatureConfig.DoubleDrop.coal.getChance() * 100);
            }
            if (FeatureConfig.DoubleDrop.emerald.enabled()) {
                JeiCompat.addValueInfoPage(registration, ModItems.emeraldPickaxe, "emerald_double_drop", FeatureConfig.DoubleDrop.emerald.getChance() * 100);
            }
            if (FeatureConfig.DoubleDrop.lapis.enabled()) {
                JeiCompat.addValueInfoPage(registration, ModItems.lapisPickaxe, "lapis_double_drop", FeatureConfig.DoubleDrop.lapis.getChance() * 100);
            }
            if (FeatureConfig.DoubleDrop.quartz.enabled()) {
                JeiCompat.addValueInfoPage(registration, ModItems.quartzPickaxe, "quartz_double_drop", FeatureConfig.DoubleDrop.quartz.getChance() * 100);
            }
            if (FeatureConfig.DoubleDrop.redstone.enabled()) {
                JeiCompat.addValueInfoPage(registration, ModItems.redstonePickaxe, "redstone_double_drop", FeatureConfig.DoubleDrop.redstone.getChance() * 100);
            }
        }
    }

    public static boolean isMoreVanillaLibLoaded() {
        return ModList.get().isLoaded(MODID);
    }
}
