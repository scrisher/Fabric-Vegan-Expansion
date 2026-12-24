package net.scrisher.veganexpansion.food;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ClearAllStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.RemoveStatusEffectsConsumeEffect;

public class ModConsumables extends Consumables {
    // Food
    public static final Consumable TOFU_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1.6F).build();
    public static final Consumable SMOKED_TOFU_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1.6F).build();
    public static final Consumable SEITAN_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1.6F).build();

    // Drink
    public static final Consumable OAT_MILK_CONSUMABLE = Consumables.defaultDrink()
            .consumeSeconds(1.6F)
            .onConsume(ClearAllStatusEffectsConsumeEffect.INSTANCE)
            .build();
    public static final Consumable SOY_MILK_CONSUMABLE = Consumables.defaultDrink()
            .consumeSeconds(1.6F)
            .onConsume(ClearAllStatusEffectsConsumeEffect.INSTANCE)
            .build();
    public static final Consumable SOY_OIL_CONSUMABLE = Consumables.defaultDrink()
            .consumeSeconds(2.0F)
            .onConsume(new RemoveStatusEffectsConsumeEffect(MobEffects.POISON))
            .sound(SoundEvents.HONEY_DRINK)
            .build();
}