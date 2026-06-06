package com.forgottenmagic;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;

public class LightningWand extends Item {
    public LightningWand(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player user, InteractionHand hand) {
        ItemStack stack = user.getItemInHand(hand);

        if (!level.isClientSide()) {

            // swing the arm they are holding the wand with
            user.swing(hand, true);
            
            // don't spawn lightning only on client
            if (level.isClientSide()) {
                return InteractionResult.PASS;
            }

            // spawn lightning at block we're looking at
            double maxRange = 32.0;
            Vec3 eyePos = user.getEyePosition();
            Vec3 lookVec = user.getViewVector(1.0F);

            // calc furthest point the wand can reach
            Vec3 endPos = eyePos.add(
                lookVec.x * maxRange,
                lookVec.y * maxRange,
                lookVec.z * maxRange
            );

            ClipContext context = new ClipContext(
                eyePos, 
                endPos, 
                ClipContext.Block.OUTLINE, 
                ClipContext.Fluid.ANY, 
                user
            );

            BlockHitResult hitResult = level.clip(context);

            // check if raycast hit a block before reaching max range
            if (hitResult.getType() != HitResult.Type.BLOCK) {
                return InteractionResult.PASS;
            }

            BlockPos targetPos = hitResult.getBlockPos();

            // spawn lightning at target
            LightningBolt lightningBolt = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
            lightningBolt.setPos(targetPos.getX() + 0.5, targetPos.getY(), targetPos.getZ() + 0.5);
            level.addFreshEntity(lightningBolt);

            // decrement the durability
            stack.hurtAndBreak(1, user, hand);

            // cooldown for magic
            user.getCooldowns().addCooldown(stack, 20);
        }

        return InteractionResult.SUCCESS;
    }
}
