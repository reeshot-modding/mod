package com.example.arcanearsenal.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public class SoulReaperItem extends SwordItem {
    private static final int COOLDOWN = 300; // 20 ticks = 1 second

    public SoulReaperItem(Tier tier, int damage, float speed, Item.Properties properties) {
        super(tier, damage, speed, properties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        attacker.heal(1.5F);
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level instanceof ServerLevel server) {
            float healing = 0.0F;
            for (LivingEntity target : Abilities.targetsAround(server, player, 6.0)) {
                if (target.hurt(server.damageSources().indirectMagic(player, player), 6.0F)) {
                    healing += 2.0F;
                    target.addEffect(new MobEffectInstance(MobEffects.WITHER, 80, 0), player);
                    server.sendParticles(ParticleTypes.SOUL, target.getX(), target.getY(0.5), target.getZ(),
                            10, 0.3, 0.4, 0.3, 0.03);
                }
            }
            player.heal(Math.min(healing, 10.0F));
            Abilities.sound(server, player, SoundEvents.WITHER_SHOOT);
            Abilities.finish(player, hand, stack, COOLDOWN);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> lines, TooltipFlag flag) {
        Abilities.tooltip(lines, "soul_reaper");
    }
}
