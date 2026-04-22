package dev.FriskTemmie.endportal_bye_bye.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EndPortalBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(EndPortalBlock.class)
public class MixinEndPortalBlock {
    /**
     * @author
     * FriskTemmie
     * @reason
     * To temporarily disable the end :3
     */
    @Overwrite()
    public void entityInside(BlockState pState, Level pLevel, BlockPos pPos, Entity pEntity) {
        // player.teleportAsync(world.getSpawnLocation());
        if (pEntity instanceof Player player) {
            var worldSpawnPos = pLevel.getSharedSpawnPos();
            // System.out.println(worldSpawnPos);
            player.teleportTo(worldSpawnPos.getX(), worldSpawnPos.getY(), worldSpawnPos.getZ());
        }
    }
}
