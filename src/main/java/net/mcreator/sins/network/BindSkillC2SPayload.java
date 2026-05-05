package net.mcreator.sins.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import net.mcreator.sins.SinsMod;

public record BindSkillC2SPayload(int slot, int skillId) implements CustomPacketPayload {
	public static final Type<BindSkillC2SPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "bind_skill_c2s"));

	public static final StreamCodec<RegistryFriendlyByteBuf, BindSkillC2SPayload> STREAM_CODEC = StreamCodec.of(
		(RegistryFriendlyByteBuf buffer, BindSkillC2SPayload message) -> {
			buffer.writeInt(message.slot);
			buffer.writeInt(message.skillId);
		},
		(RegistryFriendlyByteBuf buffer) -> new BindSkillC2SPayload(buffer.readInt(), buffer.readInt())
	);

	@Override
	public Type<BindSkillC2SPayload> type() {
		return TYPE;
	}

	public static void handleData(final BindSkillC2SPayload message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> {
				Player player = context.player();
				if (player == null)
					return;

				if (!player.level().hasChunkAt(player.blockPosition()))
					return;

				applyBind(player, message.slot(), message.skillId());
			}).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	private static void applyBind(Player player, int slot, int skillId) {
		SinsModVariables.PlayerVariables vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

		if (slot == 1) vars.BoundSkillSlot1 = skillId;
		if (slot == 2) vars.BoundSkillSlot2 = skillId;
		if (slot == 3) vars.BoundSkillSlot3 = skillId;
		if (slot == 4) vars.BoundSkillSlot4 = skillId;
		if (slot == 5) vars.BoundSkillSlot5 = skillId;
		if (slot == 6) vars.BoundSkillSlot6 = skillId;
		if (slot == 7) vars.BoundSkillSlot7 = skillId;
		if (slot == 8) vars.BoundSkillSlot8 = skillId;
		if (slot == 9) vars.BoundSkillSlot9 = skillId;
		if (slot == 10) vars.BoundSkillSlot10 = skillId;

		vars.markSyncDirty();
	}
}