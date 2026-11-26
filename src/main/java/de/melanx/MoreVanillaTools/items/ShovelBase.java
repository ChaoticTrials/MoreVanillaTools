package de.melanx.MoreVanillaTools.items;

import de.melanx.MoreVanillaTools.compat.LibCompat;
import de.melanx.MoreVanillaTools.data.MoreTags;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import javax.annotation.Nonnull;
import java.util.function.Consumer;

public class ShovelBase extends ShovelItem {

    public ShovelBase(ToolMaterial tier, Item.Properties properties, float attackDamageBaseline, float attackSpeedBaseline) {
        super(tier, attackDamageBaseline, attackSpeedBaseline, properties);
    }

    @Override
    public int getEnchantmentLevel(@Nonnull ItemInstance stack, Holder<Enchantment> enchantment) {
        if (enchantment.is(Enchantments.KNOCKBACK) && stack.is(MoreTags.SLIME_TOOLS)) {
            return 3;
        }

        return super.getEnchantmentLevel(stack, enchantment);
    }

    @Nonnull
    @Override
    public ItemEnchantments getAllEnchantments(@Nonnull ItemStack stack, @Nonnull HolderLookup.RegistryLookup<Enchantment> lookup) {
        if (!stack.is(MoreTags.SLIME_TOOLS)) {
            return super.getAllEnchantments(stack, lookup);
        }

        ItemEnchantments.Mutable allEnchantments = new ItemEnchantments.Mutable(super.getAllEnchantments(stack, lookup));
        allEnchantments.set(lookup.getOrThrow(Enchantments.KNOCKBACK), 3);

        return allEnchantments.toImmutable();
    }

    @SuppressWarnings("deprecation")
    @Override
    public void appendHoverText(@Nonnull ItemStack stack, @Nonnull TooltipContext context, @Nonnull TooltipDisplay tooltipComponents, @Nonnull Consumer<Component> tooltip, @Nonnull TooltipFlag tooltipFlag) {
        if (LibCompat.isMoreVanillaLibLoaded()) {
            LibCompat.editHoverText(this, stack, context, tooltipComponents, tooltip, tooltipFlag);
        }

        super.appendHoverText(stack, context, tooltipComponents, tooltip, tooltipFlag);
    }
}
