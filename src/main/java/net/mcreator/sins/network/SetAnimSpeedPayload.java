package net.mcreator.sins.network;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.handling.IPayloadHandler;

public record SetAnimSpeedPayload(int entityId, boolean gate, double mult, String animId) implements CustomPacketPayload {
public static final Type<SetAnimSpeedPayload> TYPE =
new Type<>(ResourceLocation.fromNamespaceAndPath("sins", "set_anim_speed"));
public static final StreamCodec<FriendlyByteBuf, SetAnimSpeedPayload> STREAM_CODEC = new StreamCodec<>() {
    @Override
    public SetAnimSpeedPayload decode(FriendlyByteBuf buf) {
        int id = buf.readVarInt();
        boolean gate = buf.readBoolean();
        double mult = buf.readDouble();
        String anim = buf.readUtf();
        return new SetAnimSpeedPayload(id, gate, mult, anim);
    }
    @Override
    public void encode(FriendlyByteBuf buf, SetAnimSpeedPayload msg) {
        buf.writeVarInt(msg.entityId());
        buf.writeBoolean(msg.gate());
        buf.writeDouble(msg.mult());
        buf.writeUtf(msg.animId());
    }
};

public static class Handler implements IPayloadHandler<SetAnimSpeedPayload> {
    @Override
    public void handle(SetAnimSpeedPayload msg, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            var level = Minecraft.getInstance().level;
            if (level == null) return;
            Entity e = level.getEntity(msg.entityId());
            if (!(e instanceof LivingEntity le)) return;

            var tag = le.getPersistentData();
            if (msg.gate()) {
                tag.putBoolean("pa_gate", true);
                tag.putDouble("pa_mult", msg.mult());
                tag.putString("pa_anim", msg.animId());
                tag.remove("sins_speed_dbg");
            } else {
                tag.putBoolean("pa_gate", false);
                tag.remove("pa_mult");
                tag.remove("pa_anim");
            }
        });
    }
}

@Override
public Type<? extends CustomPacketPayload> type() {
    return TYPE;
}
}