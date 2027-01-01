package net.yiran.morerequirement.data;

import com.google.gson.JsonElement;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.yiran.morerequirement.MoreRequirement;
import se.mickelus.mutil.data.AbstractUpdateDataPacket;
import se.mickelus.tetra.data.DataManager;

import java.util.Map;

public class MRUpdateDataPacket extends AbstractUpdateDataPacket {
    public static final Type<MRUpdateDataPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(MoreRequirement.MODID, "update_data"));

    @Override
    public Type<MRUpdateDataPacket> type() {
        return TYPE;
    }

    public MRUpdateDataPacket() {
    }

    public MRUpdateDataPacket(String directory, Map<ResourceLocation, JsonElement> data) {
        super(directory, data);
    }

    @Override
    public void handle(Player player) {
        if (!player.level().isClientSide) return;
        if (ServerLifecycleHooks.getCurrentServer() == null) {
            DataManager.registryAccess = player.registryAccess();
        }
        MRDataManager.instance.onDataReceived(this.directory, this.data);
    }
}
