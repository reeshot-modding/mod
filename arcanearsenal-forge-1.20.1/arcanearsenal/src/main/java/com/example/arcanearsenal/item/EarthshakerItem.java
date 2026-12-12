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
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public class EarthshakerItem extends SwordItem {
    private static final int COOLDOWN = 200; // 20 ticks = 1 second

    public EarthshakerItem(Tier tier, int damage, float speed, Item.Properties properties) {
        super(tier, damage, speed, properties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        target.knockback(1.0, attacker.getX() - target.getX(), attacker.getZ() - target.getZ());
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!player.onGround()) {
            return InteractionResultHolder.fail(stack);
        }
        if (level instanceof ServerLevel server) {
            for (LivingEntity target : Abilities.targetsAround(server, player, 6.0)) {
                target.hurt(server.damageSources().playerAttack(player), 7.0F);
                target.push(0.0, 0.9, 0.0);
                target.hurtMarked = true; // sends the new velocity to clients
            }
            Abilities.ring(server, player, ParticleTypes.CLOUD, 3.0);
            Abilities.ring(server, player, ParticleTypes.CRIT, 6.0);
            Abilities.sound(server, player, SoundEvents.GENERIC_EXPLODE);
            Abilities.finish(player, hand, stack, COOLDOWN);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> lines, TooltipFlag flag) {
        Abilities.tooltip(lines, "earthshaker");
    }
}
