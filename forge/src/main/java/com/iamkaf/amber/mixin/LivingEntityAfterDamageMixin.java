package com.iamkaf.amber.mixin;

import com.iamkaf.amber.AmberMod;
import com.iamkaf.amber.api.event.v1.events.common.EntityEvent;
import com.iamkaf.amber.api.event.v1.events.common.PlayerEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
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

    // Before 1.21.5 a blocked hit deals no damage and hurt returns false, so the event never reports a block.
    //? if >=1.21.5 {
    @Inject(method = "applyItemBlocking", at = @At("RETURN"))
    private void amber$captureItemBlocking(
            ServerLevel level,
            DamageSource source,
            float damage,
            //? if >=26.4 {
            CallbackInfoReturnable<Optional<Float>> cir
    ) {
        // From 26.4 vanilla counts any resolved block as blocked, including zero-damage hits.
        this.amber$blocked = cir.getReturnValue().isPresent();
    }
            //?} else {
            /*CallbackInfoReturnable<Float> cir
    ) {
        this.amber$blocked = cir.getReturnValueF() > 0.0F;
    }
            *///?}
    //?}

    //? if <1.18.1 {
    /*@Inject(
            method = "hurt",
            at = @At(
                    value = "INVOKE",
                    target =
                    "Lnet/minecraft/world/entity/LivingEntity;hurtCurrentlyUsedShield(F)V"
            )
    )
    private void amber$fireLegacyShieldBlock(
            DamageSource source,
            float damage,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!((Object) this instanceof Player player)) {
            return;
        }

        ItemStack shield = player.getUseItem();
        if (shield.isEmpty() || shield.getItem() != Items.SHIELD) {
            return;
        }

        PlayerEvents.SHIELD_BLOCK.invoker().onShieldBlock(player, shield, damage, source);
    }*/
    //?}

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
        if (!this.amber$afterDamagePending || !cir.getReturnValueZ()) {
            return;
        }

        EntityEvent.AFTER_DAMAGE.invoker().afterDamage(
                (LivingEntity) (Object) this,
                source,
                this.amber$baseDamageTaken,
                this.amber$damageTaken,
                this.amber$blocked
        );
    }

    @Unique
    private void amber$armAfterDamage(float baseDamageTaken, float damageTaken) {
        this.amber$afterDamagePending = true;
        this.amber$baseDamageTaken = baseDamageTaken;
        this.amber$damageTaken = damageTaken;
    }

    static {
        AmberMod.AMBER_MIXINS.add("LivingEntityAfterDamageMixin");
    }
}
