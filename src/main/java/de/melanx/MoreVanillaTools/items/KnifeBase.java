package de.melanx.MoreVanillaTools.items;

import org.moddingx.libx.base.ItemBase;
import org.moddingx.libx.mod.ModX;

public class KnifeBase extends ItemBase {

    public KnifeBase(ModX mod, Properties properties) {
        super(mod, properties);
    }

    // todo let's wait for Farmer's Delight port

//    public static final TagKey<Block> MINEABLE_WITH_KNIFE = BlockTags.create(FarmersDelightCompat.id("mineable/knife"));
//    public static final ItemAbility KNIFE_DIG = ItemAbility.get("knife_dig");
//    public static final ItemAbility KNIFE_HARVEST = ItemAbility.get("knife_harvest");
//
//    private static final Set<ItemAbility> KNIFE_ACTIONS = Set.of(ItemAbilities.SHEARS_CARVE, ItemAbilities.SWORD_DIG, KNIFE_DIG, KNIFE_HARVEST);
//
//    private final ToolMaterials tier;
//
//    public KnifeBase(ToolMaterials tier, Item.Properties properties) {
//        super(tier, MINEABLE_WITH_KNIFE, properties);
//        this.tier = tier;
//    }
//
//    @Nonnull
//    @Override
//    public ToolMaterials getTier() {
//        return this.tier;
//    }
//
//    @Override
//    public boolean canAttackBlock(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player) {
//        return !player.isCreative();
//    }
//
//    @Override
//    public void postHurtEnemy(@Nonnull ItemStack stack, @Nonnull LivingEntity target, @Nonnull LivingEntity attacker) {
//        stack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND);
//    }
//
//    @Override
//    public boolean isPrimaryItemFor(@Nonnull ItemStack stack, @Nonnull Holder<Enchantment> enchantment) {
//        return !enchantment.is(Enchantments.SWEEPING_EDGE) && super.isPrimaryItemFor(stack, enchantment);
//    }
//
//    @Override
//    public boolean supportsEnchantment(@Nonnull ItemStack stack, @Nonnull Holder<Enchantment> enchantment) {
//        return !enchantment.is(Enchantments.SWEEPING_EDGE) && super.supportsEnchantment(stack, enchantment);
//    }
//
//    @Override
//    public boolean canPerformAction(@Nonnull ItemStack stack, @Nonnull ItemAbility itemAbility) {
//        return KNIFE_ACTIONS.contains(itemAbility);
//    }
//
//    @Override
//    public int getEnchantmentLevel(@Nonnull ItemStack stack, Holder<Enchantment> enchantment) {
//        if (enchantment.is(Enchantments.KNOCKBACK) && stack.getItem() instanceof KnifeBase item && item.tier == ToolMaterials.SLIME) {
//            return 3;
//        }
//
//        return super.getEnchantmentLevel(stack, enchantment);
//    }
//
//    @Nonnull
//    @Override
//    public ItemEnchantments getAllEnchantments(@Nonnull ItemStack stack, @Nonnull HolderLookup.RegistryLookup<Enchantment> lookup) {
//        if (!stack.is(MoreTags.SLIME_TOOLS)) {
//            return super.getAllEnchantments(stack, lookup);
//        }
//
//        ItemEnchantments.Mutable allEnchantments = new ItemEnchantments.Mutable(super.getAllEnchantments(stack, lookup));
//
//        allEnchantments.set(lookup.getOrThrow(Enchantments.KNOCKBACK), 3);
//
//        return allEnchantments.toImmutable();
//    }
//
//    @Override
//    public void appendHoverText(@Nonnull ItemStack stack, @Nonnull TooltipContext context, @Nonnull List<Component> tooltipComponents, @Nonnull TooltipFlag tooltipFlag) {
//        if (LibCompat.isMoreVanillaLibLoaded()) {
//            LibCompat.editHoverText(this, stack, context, tooltipComponents, tooltipFlag);
//        }
//
//        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
//    }
}
