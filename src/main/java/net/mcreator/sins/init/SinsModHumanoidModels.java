package net.mcreator.sins.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.Minecraft;

import net.mcreator.sins.client.model.*;

import java.util.Map;
import java.util.Collections;

@EventBusSubscriber(Dist.CLIENT)
public class SinsModHumanoidModels {
	public static PlayerModel MODEL_DEMON_MARK;
	public static PlayerModel DEMON_ASSAULT_ONE;
	public static PlayerModel FAIRY_WINGS;
	public static PlayerModel FAIRY_WINGS_SMALL;
	public static PlayerModel GODLESS_WINGS;
	public static PlayerModel GODLESS_WINGS_3;
	public static PlayerModel GODLESS_WINGS_4;
	public static PlayerModel GODLESS_WINGS_5;

	@SubscribeEvent
	public static void initModels(EntityRenderersEvent.AddLayers event) {
		ModelDemonMark model_demon_mark_temp = new ModelDemonMark(Minecraft.getInstance().getEntityModels().bakeLayer(ModelDemonMark.LAYER_LOCATION));
		MODEL_DEMON_MARK = new PlayerModel(new ModelPart(Collections.emptyList(),
				Map.ofEntries(Map.entry("hat", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("head", model_demon_mark_temp.head), Map.entry("body", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("jacket", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("cloak", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("ear", new ModelPart(Collections.emptyList(), Collections.emptyMap())))),
				false);
		ModelDemonAssaault demon_assault_one_temp = new ModelDemonAssaault(Minecraft.getInstance().getEntityModels().bakeLayer(ModelDemonAssaault.LAYER_LOCATION));
		DEMON_ASSAULT_ONE = new PlayerModel(new ModelPart(Collections.emptyList(),
				Map.ofEntries(Map.entry("hat", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("head", demon_assault_one_temp.bipedHead), Map.entry("body", demon_assault_one_temp.bipedBody),
						Map.entry("left_arm", demon_assault_one_temp.bipedLeftArm), Map.entry("right_arm", demon_assault_one_temp.bipedRightArm), Map.entry("left_leg", demon_assault_one_temp.bipedLeftLeg),
						Map.entry("right_leg", demon_assault_one_temp.bipedRightLeg), Map.entry("left_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("right_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("left_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("right_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("jacket", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("cloak", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("ear", new ModelPart(Collections.emptyList(), Collections.emptyMap())))),
				false);
		Modelfairywings fairy_wings_temp = new Modelfairywings(Minecraft.getInstance().getEntityModels().bakeLayer(Modelfairywings.LAYER_LOCATION));
		FAIRY_WINGS = new PlayerModel(new ModelPart(Collections.emptyList(),
				Map.ofEntries(Map.entry("hat", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("head", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("body", fairy_wings_temp.bone),
						Map.entry("left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("jacket", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("cloak", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("ear", new ModelPart(Collections.emptyList(), Collections.emptyMap())))),
				false);
		Modelfairywingssmall fairy_wings_small_temp = new Modelfairywingssmall(Minecraft.getInstance().getEntityModels().bakeLayer(Modelfairywingssmall.LAYER_LOCATION));
		FAIRY_WINGS_SMALL = new PlayerModel(new ModelPart(Collections.emptyList(),
				Map.ofEntries(Map.entry("hat", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("head", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("body", fairy_wings_small_temp.bone),
						Map.entry("left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("jacket", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("cloak", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("ear", new ModelPart(Collections.emptyList(), Collections.emptyMap())))),
				false);
		ModelAngelFly godless_wings_temp = new ModelAngelFly(Minecraft.getInstance().getEntityModels().bakeLayer(ModelAngelFly.LAYER_LOCATION));
		GODLESS_WINGS = new PlayerModel(new ModelPart(Collections.emptyList(),
				Map.ofEntries(Map.entry("hat", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("head", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("body", godless_wings_temp.bone5),
						Map.entry("left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("jacket", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("cloak", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("ear", new ModelPart(Collections.emptyList(), Collections.emptyMap())))),
				false);
		ModelAngelFly3 godless_wings_3_temp = new ModelAngelFly3(Minecraft.getInstance().getEntityModels().bakeLayer(ModelAngelFly3.LAYER_LOCATION));
		GODLESS_WINGS_3 = new PlayerModel(new ModelPart(Collections.emptyList(),
				Map.ofEntries(Map.entry("hat", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("head", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("body", godless_wings_3_temp.armorBody),
						Map.entry("left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("jacket", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("cloak", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("ear", new ModelPart(Collections.emptyList(), Collections.emptyMap())))),
				false);
		ModelAngelFly4 godless_wings_4_temp = new ModelAngelFly4(Minecraft.getInstance().getEntityModels().bakeLayer(ModelAngelFly4.LAYER_LOCATION));
		GODLESS_WINGS_4 = new PlayerModel(new ModelPart(Collections.emptyList(),
				Map.ofEntries(Map.entry("hat", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("head", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("body", godless_wings_4_temp.bone5),
						Map.entry("left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("jacket", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("cloak", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("ear", new ModelPart(Collections.emptyList(), Collections.emptyMap())))),
				false);
		ModelAngelFly5 godless_wings_5_temp = new ModelAngelFly5(Minecraft.getInstance().getEntityModels().bakeLayer(ModelAngelFly5.LAYER_LOCATION));
		GODLESS_WINGS_5 = new PlayerModel(new ModelPart(Collections.emptyList(),
				Map.ofEntries(Map.entry("hat", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("head", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("body", godless_wings_5_temp.armorBody),
						Map.entry("left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_sleeve", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("left_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("right_pants", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("jacket", new ModelPart(Collections.emptyList(), Collections.emptyMap())), Map.entry("cloak", new ModelPart(Collections.emptyList(), Collections.emptyMap())),
						Map.entry("ear", new ModelPart(Collections.emptyList(), Collections.emptyMap())))),
				false);
	}
}