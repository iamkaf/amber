package com.iamkaf.amber.mixin;

import com.iamkaf.amber.AmberMod;
import com.iamkaf.amber.api.event.v1.events.common.EntityEvent;
import com.iamkaf.amber.api.event.v1.events.common.PlayerEvents;
import net.minecraft.server.level.ServerLevel;
//? if <1.19.2
/*import net.minecraft.world.InteractionResult;*/
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
//? if <1.19.2
/*import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;*/
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? if >=26.4
import java.util.Optional;

@Mixin(LivingEntity.class)
public abstract class LivingEntityAfterDamageMixin {
    @Shadow
    protected float lastHurt;

    @Unique
    private boolean amber$afterDamagePending;

    @Unique
    private float amber$baseDamageTaken;

    @Unique
    private float amber$damageTaken;

    @Unique
    private boolean amber$blocked;

    @Unique
    private boolean amber$shieldBlockPending;

    @Unique
    private float amber$shieldBlockedDamage;

    //? if <1.19.2 {
    /*@Inject(
            method = "hurt",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isSleeping()Z"),
            cancellable = true
    )
    private void amber$fireEntityDamage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        InteractionResult result = EntityEvent.ENTITY_DAMAGE.invoker()
                .onEntityDamage((LivingEntity) (Object) this, source, amount);
        if (result != InteractionResult.PASS) {
            cir.setReturnValue(false);
        }
    }

    @Inject(
            method = "die",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/Level;broadcastEntityEvent(Lnet/minecraft/world/entity/Entity;B)V"
            )
    )
    private void amber$fireEntityDeath(DamageSource source, CallbackInfo ci) {
        // Clients run death too when the server announces it; report the server's, as later versions do.
        if (((LivingEntity) (Object) this).level.isClientSide) return;
        EntityEvent.ENTITY_DEATH.invoker().onEntityDeath((LivingEntity) (Object) this, source);
    }
    *///?}

    @Inject(
            //? if >=1.21.2
            method = "hurtServer",
            //? if <1.21.2
            /*method = "hurt",*/
            at = @At("HEAD")
    )
    private void amber$resetAfterDamageState(
            //? if >=1.21.2
            ServerLevel level,
            DamageSource source,
            float damage,
            CallbackInfoReturnable<Boolean> cir
    ) {
        this.amber$afterDamagePending = false;
        this.amber$baseDamageTaken = 0.0F;
        this.amber$damageTaken = 0.0F;
        this.amber$blocked = false;
        this.amber$shieldBlockPending = false;
        this.amber$shieldBlockedDamage = 0.0F;
    }

    // A blocked hit is reported at the end of hurt, after the damage cooldown has had its say.
    //? if >=1.21.5 {
    @Inject(
            method = "applyItemBlocking",
            at = @At("RETURN")
    )
    private void amber$captureShieldBlock(
            ServerLevel level,
            DamageSource source,
            float damage,
            //? if >=26.4 {
            CallbackInfoReturnable<Optional<Float>> cir
    ) {
        // From 26.4 vanilla counts any resolved block as blocked, including zero-damage hits.
        boolean blocked = cir.getReturnValue().isPresent();
            //?} else {
            /*CallbackInfoReturnable<Float> cir
    ) {
        boolean blocked = cir.getReturnValueF() > 0.0F;
            *///?}
        this.amber$blocked = blocked;
        this.amber$shieldBlockPending = blocked;
        this.amber$shieldBlockedDamage = damage;
    }
    //?} else {
    /*// Before 1.21.5 a blocked hit deals no damage and hurt returns false, so the after-damage event never reports a block.
    @Inject(
            //? if >=1.21.2
            method = "hurtServer",
            //? if <1.21.2
            //method = "hurt",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurtCurrentlyUsedShield(F)V"
            )
    )
    private void amber$captureLegacyShieldBlock(
            //? if >=1.21.2
            ServerLevel level,
            DamageSource source,
            float damage,
            CallbackInfoReturnable<Boolean> cir
    ) {
        this.amber$shieldBlockPending = true;
        this.amber$shieldBlockedDamage = damage;
    }
    *///?}

    @Inject(
            //? if >=1.21.2
            method = "hurtServer",
            //? if <1.21.2
            /*method = "hurt",*/
            at = @At(
                    value = "INVOKE",
                    target =
                    //? if >=1.21.2
                    "Lnet/minecraft/world/entity/LivingEntity;actuallyHurt(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)V",
                    //? if <1.21.2
                    /*"Lnet/minecraft/world/entity/LivingEntity;actuallyHurt(Lnet/minecraft/world/damagesource/DamageSource;F)V",*/
                    ordinal = 0
            )
    )
    private void amber$captureReducedDamage(
            //? if >=1.21.2
            ServerLevel level,
            DamageSource source,
            float damage,
            CallbackInfoReturnable<Boolean> cir
    ) {
        this.amber$armAfterDamage(damage - this.lastHurt, damage);
    }

    @Inject(
            //? if >=1.21.2
            method = "hurtServer",
            //? if <1.21.2
            /*method = "hurt",*/
            at = @At(
                    value = "INVOKE",
                    target =
                    //? if >=1.21.2
                    "Lnet/minecraft/world/entity/LivingEntity;actuallyHurt(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)V",
                    //? if <1.21.2
                    /*"Lnet/minecraft/world/entity/LivingEntity;actuallyHurt(Lnet/minecraft/world/damagesource/DamageSource;F)V",*/
                    ordinal = 1
            )
    )
    private void amber$captureFullDamage(
            //? if >=1.21.2
            ServerLevel level,
            DamageSource source,
            float damage,
            CallbackInfoReturnable<Boolean> cir
    ) {
        this.amber$armAfterDamage(damage, damage);
    }

    @Inject(
            //? if >=1.21.2
            method = "hurtServer",
            //? if <1.21.2
            /*method = "hurt",*/
            at = @At("TAIL")
    )
    private void amber$fireAfterDamage(
            //? if >=1.21.2
            ServerLevel level,
            DamageSource source,
            float damage,
            CallbackInfoReturnable<Boolean> cir
    ) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (this.amber$afterDamagePending && cir.getReturnValueZ()) {
            EntityEvent.AFTER_DAMAGE.invoker().afterDamage(
                    entity,
                    source,
                    this.amber$baseDamageTaken,
                    this.amber$damageTaken,
                    this.amber$blocked
            );
        }

        if (entity instanceof Player player && this.amber$shieldBlockPending) {
            ItemStack shield = amber$findBlockingShield(player);
            if (!shield.isEmpty()) {
                PlayerEvents.SHIELD_BLOCK.invoker().onShieldBlock(player, shield, this.amber$shieldBlockedDamage, source);
            }
        }
    }

    @Unique
    private void amber$armAfterDamage(float baseDamageTaken, float damageTaken) {
        this.amber$afterDamagePending = true;
        this.amber$baseDamageTaken = baseDamageTaken;
        this.amber$damageTaken = damageTaken;
    }

    @Unique
    private static ItemStack amber$findBlockingShield(Player player) {
        if (!player.isBlocking()) {
            return ItemStack.EMPTY;
        }

        return amber$findCarriedShield(player);
    }

    @Unique
    private static ItemStack amber$findCarriedShield(Player player) {
        ItemStack mainHand = player.getMainHandItem();
        if (mainHand.getItem() instanceof ShieldItem) {
            return mainHand;
        }

        ItemStack offHand = player.getOffhandItem();
        if (offHand.getItem() instanceof ShieldItem) {
            return offHand;
        }

        return ItemStack.EMPTY;
    }

    static {
        AmberMod.AMBER_MIXINS.add("LivingEntityAfterDamageMixin");
    }
}
