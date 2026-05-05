package net.mcreator.sins.fairyforest;

import net.mcreator.sins.SinsMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public final class FairyForestKingMenuPayloads {
	private FairyForestKingMenuPayloads() {}

	public record C2SRequestMenu() implements CustomPacketPayload {
		public static final Type<C2SRequestMenu> TYPE =
			new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "ff_c2s_request_menu"));

		public static final StreamCodec<RegistryFriendlyByteBuf, C2SRequestMenu> STREAM_CODEC =
			StreamCodec.of((buf, msg) -> {}, buf -> new C2SRequestMenu());

		@Override
		public Type<? extends CustomPacketPayload> type() {
			return TYPE;
		}
	}

	public record C2SAction(int actionId) implements CustomPacketPayload {
		public static final Type<C2SAction> TYPE =
			new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "ff_c2s_action"));

		public static final StreamCodec<RegistryFriendlyByteBuf, C2SAction> STREAM_CODEC =
			StreamCodec.of(
				(buf, msg) -> buf.writeVarInt(msg.actionId()),
				buf -> new C2SAction(buf.readVarInt())
			);

		@Override
		public Type<? extends CustomPacketPayload> type() {
			return TYPE;
		}
	}

	public record S2COpenMenu(
		boolean planted,
		String kingName,
		boolean kingOnline,
		int accessMode,
		boolean sanctuarySealed,
		int sanctuarySealProgress,
		boolean centralGrowthPaused,
		boolean forestGrowthPaused,
		String sourceState,
		int forestTier,
		int treeTier,
		int radius,
		boolean fountainPresent,
		int fountainCurrent,
		int fountainMax,
		int bloodNourishment,
		int corruption,
		int vitality,
		int treeCoreHealth,
		int treeCoreMaxHealth,
		boolean treeDestroyed,
		String barrierState,
		int barrierEnergyCurrent,
		int barrierEnergyMax,
		boolean barrierCollapsed,
		String sourceShieldState
	) implements CustomPacketPayload {

		public static final Type<S2COpenMenu> TYPE =
			new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "ff_s2c_open_menu"));

		public static final StreamCodec<RegistryFriendlyByteBuf, S2COpenMenu> STREAM_CODEC =
			StreamCodec.of((buf, msg) -> {
				buf.writeBoolean(msg.planted());
				buf.writeUtf(msg.kingName());
				buf.writeBoolean(msg.kingOnline());
				buf.writeVarInt(msg.accessMode());
				buf.writeBoolean(msg.sanctuarySealed());
				buf.writeVarInt(msg.sanctuarySealProgress());
				buf.writeBoolean(msg.centralGrowthPaused());
				buf.writeBoolean(msg.forestGrowthPaused());
				buf.writeUtf(msg.sourceState());
				buf.writeVarInt(msg.forestTier());
				buf.writeVarInt(msg.treeTier());
				buf.writeVarInt(msg.radius());
				buf.writeBoolean(msg.fountainPresent());
				buf.writeVarInt(msg.fountainCurrent());
				buf.writeVarInt(msg.fountainMax());
				buf.writeVarInt(msg.bloodNourishment());
				buf.writeVarInt(msg.corruption());
				buf.writeVarInt(msg.vitality());
				buf.writeVarInt(msg.treeCoreHealth());
				buf.writeVarInt(msg.treeCoreMaxHealth());
				buf.writeBoolean(msg.treeDestroyed());
				buf.writeUtf(msg.barrierState());
				buf.writeVarInt(msg.barrierEnergyCurrent());
				buf.writeVarInt(msg.barrierEnergyMax());
				buf.writeBoolean(msg.barrierCollapsed());
				buf.writeUtf(msg.sourceShieldState());
			}, buf -> new S2COpenMenu(
				buf.readBoolean(),
				buf.readUtf(),
				buf.readBoolean(),
				buf.readVarInt(),
				buf.readBoolean(),
				buf.readVarInt(),
				buf.readBoolean(),
				buf.readBoolean(),
				buf.readUtf(),
				buf.readVarInt(),
				buf.readVarInt(),
				buf.readVarInt(),
				buf.readBoolean(),
				buf.readVarInt(),
				buf.readVarInt(),
				buf.readVarInt(),
				buf.readVarInt(),
				buf.readVarInt(),
				buf.readVarInt(),
				buf.readVarInt(),
				buf.readBoolean(),
				buf.readUtf(),
				buf.readVarInt(),
				buf.readVarInt(),
				buf.readBoolean(),
				buf.readUtf()
			));

		@Override
		public Type<? extends CustomPacketPayload> type() {
			return TYPE;
		}
	}
}