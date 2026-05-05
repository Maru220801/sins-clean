package net.mcreator.sins.network.frenzy;

import net.neoforged.neoforge.network.handling.IPayloadContext;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;

public record C2SMarkScrollPayload(int dir) implements CustomPacketPayload {
	public static final Type<C2SMarkScrollPayload> TYPE =
			new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "c2s_mark_scroll"));

	public static final StreamCodec<RegistryFriendlyByteBuf, C2SMarkScrollPayload> STREAM_CODEC =
			StreamCodec.of((buf, msg) -> buf.writeInt(msg.dir),
					buf -> new C2SMarkScrollPayload(buf.readInt()));

	@Override
	public Type<C2SMarkScrollPayload> type() {
		return TYPE;
	}

	public static void handleData(final C2SMarkScrollPayload message, final IPayloadContext context) {
		if (context.flow() != PacketFlow.SERVERBOUND) return;

		context.enqueueWork(() -> {
			if (!(context.player() instanceof ServerPlayer sp)) return;
			if (sp.getPersistentData().getBoolean("sins_frenzy")) return;

			SinsModVariables.PlayerVariables vars = sp.getData(SinsModVariables.PLAYER_VARIABLES);
			if ((int) vars.Demon != 1) return;

			if ((int) vars.DmStage <= 0) {
				sp.displayClientMessage(Component.literal("Demon Mark is dormant. (Meditation>=10 + get hit: chance to awaken via loss of control)"), true);
				return;
			}
			if (vars.DmCd > 0) {
				sp.displayClientMessage(Component.literal("Demon Mark cooldown: " + (int)(vars.DmCd / 20) + "s"), true);
				return;
			}

			double step = 2.5;
			vars.DemonMarkPickPower = clamp(vars.DemonMarkPickPower + (message.dir * step), 0.0, 300.0);
			vars.markSyncDirty();
		}).exceptionally(e -> {
			context.connection().disconnect(Component.literal(e.getMessage()));
			return null;
		});
	}

	private static double clamp(double v, double a, double b) {
		return Math.max(a, Math.min(b, v));
	}
}