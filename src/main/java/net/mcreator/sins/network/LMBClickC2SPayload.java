package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.init.SinsModMobEffects;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;

public record LMBClickC2SPayload(boolean press) implements CustomPacketPayload {
	public static final Type<LMBClickC2SPayload> TYPE =
			new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "lmb_click"));

	public static final StreamCodec<RegistryFriendlyByteBuf, LMBClickC2SPayload> STREAM_CODEC =
			StreamCodec.of(
					(RegistryFriendlyByteBuf buf, LMBClickC2SPayload msg) -> buf.writeBoolean(msg.press()),
					(RegistryFriendlyByteBuf buf) -> new LMBClickC2SPayload(buf.readBoolean())
			);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public static final IPayloadHandler<LMBClickC2SPayload> HANDLER = (msg, ctx) -> {
		ctx.enqueueWork(() -> {
			var pl = ctx.player();
			if (!(pl instanceof ServerPlayer sp)) return;

			boolean hasSword = sp.getMainHandItem().is(ItemTags.SWORDS);
			boolean hasLightBlade = sp.hasEffect(SinsModMobEffects.GODLIGHTBLADE);

			System.out.println("=== LMBClickC2SPayload DEBUG ===");
			System.out.println("Player: " + sp.getName().getString());
			System.out.println("Press: " + msg.press());
			System.out.println("Main hand item: " + sp.getMainHandItem());
			System.out.println("Has sword tag: " + hasSword);
			System.out.println("Has GODLIGHTBLADE: " + hasLightBlade);

			if (!hasSword && !hasLightBlade) {
				System.out.println("LMB BLOCKED: no sword and no GODLIGHTBLADE");
				return;
			}

			System.out.println("LMB PASSED GUARD");

			if (msg.press()) {
				System.out.println("Calling LKMClickBattleSystemProcedure");
				net.mcreator.sins.procedures.LKMClickBattleSystemProcedure.execute(
						sp.level(), sp.getX(), sp.getY(), sp.getZ(), sp
				);
			} else {
				System.out.println("Calling LKMReleaseBattleSystemProcedure");
				net.mcreator.sins.procedures.LKMReleaseBattleSystemProcedure.execute(
						sp.level(), sp.getX(), sp.getY(), sp.getZ(), sp
				);
			}
		});
	};
}