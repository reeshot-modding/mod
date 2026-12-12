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
import net.minecraft.world.phys.Vec3;

public class RiftbladeItem extends SwordItem {
    private static final int COOLDOWN = 60; // 20 ticks = 1 second

    public RiftbladeItem(Tier tier, int damage, float speed, Item.Properties properties) {
        super(tier, damage, speed, properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level instanceof ServerLevel server) {
            Vec3 look = player.getLookAngle();
            // Stop at the first wall so you can't blink through it.
            double range = player.pick(12.0, 1.0F, false).getLocation().distanceTo(player.getEyePosition());
            for (double distance = range; distance >= 1.0; distance -= 0.5) {
                Vec3 offset = look.scale(distance);
                if (server.noCollision(player, player.getBoundingBox().move(offset))) {
                    Vec3 end = player.position().add(offset);
                    server.sendParticles(ParticleTypes.PORTAL, player.getX(), player.getY(0.5), player.getZ(),
                            30, 0.3, 0.6, 0.3, 0.2);
                    player.stopRiding();
                    player.teleportTo(end.x, end.y, end.z);
                    player.fallDistance = 0.0F;
                    Abilities.sound(server, player, SoundEvents.ENDERMAN_TELEPORT);
                    break;
                }
            }
            Abilities.finish(player, hand, stack, COOLDOWN);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> lines, TooltipFlag flag) {
        Abilities.tooltip(lines, "riftblade");
    }
}
