package net.ledok.effectivearmor.mixin;

import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LivingEntity.class)
public abstract class LivingEntityDamageMixin {

    /**
     * Redirects the call to the vanilla armor formula in CombatRules.getDamageAfterAbsorb.
     * This is the ideal, compatible way to implement this feature. It allows other mods
     * to modify the effective armor and toughness values before our formula is applied.
     *
     * @param livingEntity The entity taking damage.
     * @param damage The incoming damage amount.
     * @param source The source of the damage.
     * @param armor The effective armor value after modifications from other mods.
     * @param toughness The effective armor toughness value.
     * @return The damage after applying our custom mitigation formula.
     */
    @Redirect(
            method = "getDamageAfterArmorAbsorb(Lnet/minecraft/world/damagesource/DamageSource;F)F",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/damagesource/CombatRules;getDamageAfterAbsorb(Lnet/minecraft/world/entity/LivingEntity;FLnet/minecraft/world/damagesource/DamageSource;FF)F"
            )
    )
    private float redirectArmorFormula(LivingEntity livingEntity, float damage, DamageSource source, float armor, float toughness) {
        // If the entity has no effective armor, there's no need to change the damage.
        if (armor <= 0) {
            // When armor is 0, our formula results in the original damage, so we can return early.
            return damage;
        }

        // Apply our new formula: rawDamage / (1 + (armor / 100.0))
        // We use the 'armor' value passed to this method, which is the effective armor
        // after other mods (like armor shred/penetration) have done their work.
        // We ignore 'toughness' as it's not part of our desired formula.
        double postMitigationDamage = damage / (1.0 + (armor / 100.0));

        return (float) postMitigationDamage;
    }
}
