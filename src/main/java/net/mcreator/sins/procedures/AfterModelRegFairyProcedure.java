package net.mcreator.sins.procedures;

import org.joml.Vector3f;

import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.EntityModel;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModHumanoidModels;

import javax.annotation.Nullable;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Collection;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

@EventBusSubscriber(Dist.CLIENT)
public class AfterModelRegFairyProcedure {
	@SubscribeEvent
	public static void onPlayerRendered(RenderPlayerEvent.Pre event) {
		execute(event, event.getEntity(), event);
	}

	public static void offsetScale(PlayerModel model, Vector3f offset) {
		model.head.offsetScale(offset);
		model.head.y += offset.x() > 0 ? 0.05 : -0.05;
		model.body.offsetScale(offset);
		model.leftArm.offsetScale(offset);
		model.rightArm.offsetScale(offset);
		model.leftLeg.offsetScale(offset);
		model.rightLeg.offsetScale(offset);
		model.hat.offsetScale(offset);
		model.hat.y += offset.x() > 0 ? 0.05 : -0.05;
		model.jacket.offsetScale(offset);
		model.leftSleeve.offsetScale(offset);
		model.rightSleeve.offsetScale(offset);
		model.leftPants.offsetScale(offset);
		model.rightPants.offsetScale(offset);
	}

	public static Collection<Runnable> capes = new ConcurrentLinkedQueue<>();

	public static void renderHumanoid(RenderPlayerEvent playerRenderEvent, PlayerModel model, VertexConsumer vertexConsumer) {
		PoseStack poseStack = playerRenderEvent.getPoseStack();
		((HumanoidModel) playerRenderEvent.getRenderer().getModel()).copyPropertiesTo(model);
		AbstractClientPlayer eventEntity_ = (AbstractClientPlayer) playerRenderEvent.getEntity();
		float partialTick = playerRenderEvent.getPartialTick();
		model.attackTime = eventEntity_.getAttackAnim(partialTick);
		float limbSwing = eventEntity_.walkAnimation.position(partialTick);
		float limbSwingAmount = eventEntity_.walkAnimation.speed(partialTick);
		float ageInTicks = eventEntity_.tickCount + partialTick;
		float interpolatedBodyYaw = Mth.rotLerp(partialTick, eventEntity_.yBodyRotO, eventEntity_.yBodyRot);
		float interpolatedHeadYaw = Mth.rotLerp(partialTick, eventEntity_.yHeadRotO, eventEntity_.yHeadRot);
		float netHeadYaw = interpolatedHeadYaw - interpolatedBodyYaw;
		float headPitch = Mth.lerp(partialTick, eventEntity_.xRotO, eventEntity_.getXRot());
		poseStack.pushPose();
		model.prepareMobModel(eventEntity_, limbSwing, limbSwingAmount, partialTick);
		CompoundTag playerData = eventEntity_.getPersistentData();
		float oldAnimationProgress = 0;
		float oldAgeInTicks = 0;
		if (playerData.contains("PlayerAnimationProgress")) {
			oldAnimationProgress = playerData.getFloat("PlayerAnimationProgress");
			oldAgeInTicks = playerData.getFloat("LastTickTime");
		}
		model.setupAnim(eventEntity_, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		if (playerData.contains("PlayerAnimationProgress") && playerData.getFloat("PlayerAnimationProgress") > 0) {
			playerData.putFloat("PlayerAnimationProgress", oldAnimationProgress);
			playerData.putFloat("LastTickTime", oldAgeInTicks);
		} else if (oldAnimationProgress > 0) {
			model.setupAnim(eventEntity_, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
		playerRenderEvent.getRenderer().setupRotations(eventEntity_, poseStack, ageInTicks, interpolatedBodyYaw, partialTick, 0);
		poseStack.scale(-0.938f, -0.938f, 0.938f);
		poseStack.translate(0.0D, -1.501, 0.0D);
		Vector3f offset = new Vector3f(0.015f);
		offsetScale(model, offset);
		if (!capes.isEmpty()) {
			capes.forEach(cape -> cape.run());
			capes.clear();
		}
		model.renderToBuffer(poseStack, vertexConsumer, playerRenderEvent.getPackedLight(), LivingEntityRenderer.getOverlayCoords(eventEntity_, 0));
		offset.negate();
		offsetScale(model, offset);
		poseStack.popPose();
	}

	public static void renderEntity(RenderPlayerEvent playerRenderEvent, EntityModel model, VertexConsumer vertexConsumer) {
		PoseStack poseStack = playerRenderEvent.getPoseStack();
		playerRenderEvent.getRenderer().getModel().copyPropertiesTo(model);
		AbstractClientPlayer eventEntity_ = (AbstractClientPlayer) playerRenderEvent.getEntity();
		float partialTick = playerRenderEvent.getPartialTick();
		float limbSwing = eventEntity_.walkAnimation.position(partialTick);
		float limbSwingAmount = eventEntity_.walkAnimation.speed(partialTick);
		float ageInTicks = eventEntity_.tickCount + partialTick;
		float interpolatedBodyYaw = Mth.rotLerp(partialTick, eventEntity_.yBodyRotO, eventEntity_.yBodyRot);
		float interpolatedHeadYaw = Mth.rotLerp(partialTick, eventEntity_.yHeadRotO, eventEntity_.yHeadRot);
		float netHeadYaw = interpolatedHeadYaw - interpolatedBodyYaw;
		float headPitch = Mth.lerp(partialTick, eventEntity_.xRotO, eventEntity_.getXRot());
		poseStack.pushPose();
		playerRenderEvent.getRenderer().setupRotations(eventEntity_, poseStack, ageInTicks, interpolatedBodyYaw, partialTick, 0);
		poseStack.scale(-0.938f, -0.938f, 0.938f);
		poseStack.translate(0.0D, -1.501, 0.0D);
		model.prepareMobModel(eventEntity_, limbSwing, limbSwingAmount, partialTick);
		model.setupAnim(eventEntity_, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		model.renderToBuffer(poseStack, vertexConsumer, playerRenderEvent.getPackedLight(), LivingEntityRenderer.getOverlayCoords(eventEntity_, 0));
		poseStack.popPose();
	}

	public static void execute(Entity entity, RenderPlayerEvent playerRenderEvent) {
		execute(null, entity, playerRenderEvent);
	}

	private static void execute(@Nullable Event event, Entity entity, RenderPlayerEvent playerRenderEvent) {
		if (entity == null || playerRenderEvent == null)
			return;
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(MobEffects.INVISIBILITY))) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Fairy == 1) {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana >= 5000 && entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana < 10000) {
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 1) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/glaksiniasmall.png");
					}
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 2) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/kingbluesmall.png");
					}
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 3) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/kingorangesmall.png");
					}
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 4) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/kingwingsmall.png");
					}
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 5) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/wingsredsmall.png");
					}
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 6) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/wings1small.png");
					}
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 7) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/wings3small.png");
					}
					{
						ResourceLocation texture = SinsModVariables.fairywingstex;
						renderHumanoid(playerRenderEvent, SinsModHumanoidModels.FAIRY_WINGS_SMALL, playerRenderEvent.getMultiBufferSource().getBuffer(RenderType.dragonExplosionAlpha(texture)));
					}
				} else if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana >= 10000) {
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 1) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/glaksinia.png");
					}
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 2) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/kingblue.png");
					}
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 3) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/kingorange.png");
					}
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 4) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/kingwings.png");
					}
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 5) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/wingsred.png");
					}
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 6) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/wings1.png");
					}
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).FairyWings == 7) {
						SinsModVariables.fairywingstex = ResourceLocation.fromNamespaceAndPath("sins", "textures/entities/wings3.png");
					}
					{
						ResourceLocation texture = SinsModVariables.fairywingstex;
						renderHumanoid(playerRenderEvent, SinsModHumanoidModels.FAIRY_WINGS, playerRenderEvent.getMultiBufferSource().getBuffer(RenderType.dragonExplosionAlpha(texture)));
					}
				}
			}
		}
	}
}