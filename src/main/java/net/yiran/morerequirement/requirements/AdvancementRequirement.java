package net.yiran.morerequirement.requirements;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.ItemAbility;
import se.mickelus.tetra.craftingeffect.condition.CraftingEffectCondition;
import se.mickelus.tetra.module.schematic.CraftingContext;
import se.mickelus.tetra.module.schematic.UpgradeSchematic;
import se.mickelus.tetra.module.schematic.requirement.CraftingRequirement;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Map;

public class AdvancementRequirement implements CraftingRequirement, CraftingEffectCondition {
    public ResourceLocation advancement;

    @Override
    public boolean test(ResourceLocation[] unlocks, ItemStack upgradedStack, String slot, boolean isReplacing, Player player, ItemStack[] materials, Map<ItemAbility, Integer> tools, UpgradeSchematic schematic, Level world, BlockPos pos, BlockState blockState) {
        return test(player);
    }

    private boolean test(Player player) {
        if (player instanceof ServerPlayer serverPlayer) {
            var holder = serverPlayer.getServer().getAdvancements().get(advancement);
            return holder != null && serverPlayer.getAdvancements().getOrStartProgress(holder).isDone();
        }
        return FMLEnvironment.dist == Dist.CLIENT && Minecraft.getInstance().getConnection().getAdvancements().get(advancement) != null;
    }

    @Override
    public boolean test(CraftingContext cxt) {
        return test(cxt.player);
    }

    @Nullable
    @Override
    public List<Component> getDescription() {
        if (!advancement.getNamespace().equals("minecraft"))
            return List.of(Component.translatable("more_requirement.holo.advancement_requirement",
                    Component.translatable(advancement.getNamespace() + ".advancements." + advancement.getPath().replace("/", ".") + ".title")
            ));
        else
            return List.of(Component.translatable("more_requirement.holo.advancement_requirement",
                    Component.translatable("advancements." + advancement.getPath().replace("/", ".") + ".title")
            ));
    }

}
