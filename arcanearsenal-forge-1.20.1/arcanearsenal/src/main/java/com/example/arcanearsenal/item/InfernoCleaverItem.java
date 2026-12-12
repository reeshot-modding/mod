package com.example.arcanearsenal.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public class InfernoCleaverItem extends AxeItem {
    private static final int COOLDOWN = 160; // 20 ticks = 1 second

    public InfernoCleaverItem(Tier tier, float damage, float speed, Item.Properties properties) {
        super(tier, damage, speed, properties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        target.setSecondsOnFire(5);
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level instanceof ServerLevel server) {
            for (LivingEntity target : Abilities.targetsAround(server, player, 4.5)) {
                target.hurt(server.damageSources().playerAttack(player), 5.0F);
                target.setSecondsOnFire(8);
            }
            Abilities.ring(server, player, ParticleTypes.FLAME, 2.0);
            Abilities.ring(server, player, ParticleTypes.FLAME, 4.5);
            Abilities.sound(server, player, SoundEvents.BLAZE_SHOOT);
            Abilities.finish(player, hand, stack, COOLDOWN);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> lines, TooltipFlag flag) {
        Abilities.tooltip(lines, "inferno_cleaver");
    }
}
