package com.example.arcanearsenal.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class StormcallerItem extends SwordItem {
    private static final int COOLDOWN = 160; // 20 ticks = 1 second

    public StormcallerItem(Tier tier, int damage, float speed, Item.Properties properties) {
        super(tier, damage, speed, properties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        // Passive: wet targets get zapped into the air.
        if (target.isInWaterOrRain()) {
            target.push(0.0, 0.4, 0.0);
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        HitResult hit = player.pick(40.0, 1.0F, false);
        Vec3 spot = hit.getLocation();
        // Needs a block in range, and far enough away that you don't zap yourself.
        if (hit.getType() != HitResult.Type.BLOCK || spot.distanceTo(player.position()) < 5.0) {
            return InteractionResultHolder.fail(stack);
        }
        if (level instanceof ServerLevel server) {
            LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(server);
            if (bolt != null) {
                bolt.moveTo(spot);
                if (player instanceof ServerPlayer serverPlayer) bolt.setCause(serverPlayer);
                server.addFreshEntity(bolt);
            }
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, spot.x, spot.y + 1, spot.z, 40, 0.5, 1.0, 0.5, 0.2);
            Abilities.finish(player, hand, stack, COOLDOWN);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> lines, TooltipFlag flag) {
        Abilities.tooltip(lines, "stormcaller");
    }
}
