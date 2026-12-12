package com.example.arcanearsenal.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;

/** Shared helpers for all the weapon abilities. */
final class Abilities {
    private Abilities() {}

    /** Living things around the player that an ability is allowed to hit. */
    static List<LivingEntity> targetsAround(Level level, Player player, double radius) {
        return level.getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(radius, 2.0, radius),
                e -> canHit(player, e) && e.distanceTo(player) <= radius);
    }

    private static boolean canHit(Player player, LivingEntity e) {
        if (e == player || !e.isAlive() || e instanceof ArmorStand || player.isAlliedTo(e)) return false;
        if (e instanceof Player other && (other.isSpectator() || !player.canHarmPlayer(other))) return false;
        // Never hurt your own pets.
        return !(e instanceof OwnableEntity pet && player.getUUID().equals(pet.getOwnerUUID()));
    }

    /** Starts the cooldown and wears down the weapon. Call on the server only. */
    static void finish(Player player, InteractionHand hand, ItemStack stack, int cooldownTicks) {
        player.getCooldowns().addCooldown(stack.getItem(), cooldownTicks);
        stack.hurtAndBreak(3, player, p -> p.broadcastBreakEvent(hand));
    }

    static void sound(Level level, Player player, SoundEvent sound) {
        level.playSound(null, player.blockPosition(), sound, SoundSource.PLAYERS, 1.0F, 1.0F);
    }

    /** A flat circle of particles around the player. */
    static void ring(ServerLevel level, Player player, ParticleOptions particle, double radius) {
        for (int i = 0; i < 48; i++) {
            double angle = Math.PI * 2 * i / 48;
            level.sendParticles(particle,
                    player.getX() + Math.cos(angle) * radius,
                    player.getY() + 0.3,
                    player.getZ() + Math.sin(angle) * radius,
                    2, 0.1, 0.1, 0.1, 0.01);
        }
    }

    static void tooltip(List<Component> lines, String itemName) {
        lines.add(Component.translatable("tooltip.arcanearsenal." + itemName + ".passive")
                .withStyle(ChatFormatting.GRAY));
        lines.add(Component.translatable("tooltip.arcanearsenal." + itemName + ".active")
                .withStyle(ChatFormatting.GOLD));
    }
}
