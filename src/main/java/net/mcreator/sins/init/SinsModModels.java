/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sins.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.sins.client.model.*;

@EventBusSubscriber(Dist.CLIENT)
public class SinsModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modelkureshusarm.LAYER_LOCATION, Modelkureshusarm::createBodyLayer);
		event.registerLayerDefinition(Modelslayer.LAYER_LOCATION, Modelslayer::createBodyLayer);
		event.registerLayerDefinition(ModelAngelFly5.LAYER_LOCATION, ModelAngelFly5::createBodyLayer);
		event.registerLayerDefinition(ModelGiantMetal1.LAYER_LOCATION, ModelGiantMetal1::createBodyLayer);
		event.registerLayerDefinition(ModelIceSpearsUpShift1.LAYER_LOCATION, ModelIceSpearsUpShift1::createBodyLayer);
		event.registerLayerDefinition(ModelAngelFly4.LAYER_LOCATION, ModelAngelFly4::createBodyLayer);
		event.registerLayerDefinition(ModelGiantMetal2.LAYER_LOCATION, ModelGiantMetal2::createBodyLayer);
		event.registerLayerDefinition(Modelfairywing2.LAYER_LOCATION, Modelfairywing2::createBodyLayer);
		event.registerLayerDefinition(ModelFallingStone.LAYER_LOCATION, ModelFallingStone::createBodyLayer);
		event.registerLayerDefinition(ModelIceSpearsUpShift2.LAYER_LOCATION, ModelIceSpearsUpShift2::createBodyLayer);
		event.registerLayerDefinition(ModelGiantMetal.LAYER_LOCATION, ModelGiantMetal::createBodyLayer);
		event.registerLayerDefinition(ModelFairySKil.LAYER_LOCATION, ModelFairySKil::createBodyLayer);
		event.registerLayerDefinition(ModelGodlessSkillVer.LAYER_LOCATION, ModelGodlessSkillVer::createBodyLayer);
		event.registerLayerDefinition(Modeltestjavaitem.LAYER_LOCATION, Modeltestjavaitem::createBodyLayer);
		event.registerLayerDefinition(ModelIceSpearss.LAYER_LOCATION, ModelIceSpearss::createBodyLayer);
		event.registerLayerDefinition(ModelAngelFly.LAYER_LOCATION, ModelAngelFly::createBodyLayer);
		event.registerLayerDefinition(ModelSunRitta11.LAYER_LOCATION, ModelSunRitta11::createBodyLayer);
		event.registerLayerDefinition(ModelIceSk4.LAYER_LOCATION, ModelIceSk4::createBodyLayer);
		event.registerLayerDefinition(Modelfairywings.LAYER_LOCATION, Modelfairywings::createBodyLayer);
		event.registerLayerDefinition(ModelSunRitta13.LAYER_LOCATION, ModelSunRitta13::createBodyLayer);
		event.registerLayerDefinition(ModelGolemGS5.LAYER_LOCATION, ModelGolemGS5::createBodyLayer);
		event.registerLayerDefinition(ModelSunRitta14.LAYER_LOCATION, ModelSunRitta14::createBodyLayer);
		event.registerLayerDefinition(ModelFs8.LAYER_LOCATION, ModelFs8::createBodyLayer);
		event.registerLayerDefinition(ModelDemonAssaault.LAYER_LOCATION, ModelDemonAssaault::createBodyLayer);
		event.registerLayerDefinition(Modelchastiefol.LAYER_LOCATION, Modelchastiefol::createBodyLayer);
		event.registerLayerDefinition(Modelbluedemonfirst.LAYER_LOCATION, Modelbluedemonfirst::createBodyLayer);
		event.registerLayerDefinition(ModelDemonMark.LAYER_LOCATION, ModelDemonMark::createBodyLayer);
		event.registerLayerDefinition(ModelSunRitta9.LAYER_LOCATION, ModelSunRitta9::createBodyLayer);
		event.registerLayerDefinition(ModelAngelFly3.LAYER_LOCATION, ModelAngelFly3::createBodyLayer);
		event.registerLayerDefinition(Modeldmcontrol1.LAYER_LOCATION, Modeldmcontrol1::createBodyLayer);
		event.registerLayerDefinition(ModelSunRitta15.LAYER_LOCATION, ModelSunRitta15::createBodyLayer);
		event.registerLayerDefinition(Modelslayershuriken.LAYER_LOCATION, Modelslayershuriken::createBodyLayer);
		event.registerLayerDefinition(Modelfairywingssmall.LAYER_LOCATION, Modelfairywingssmall::createBodyLayer);
	}
}