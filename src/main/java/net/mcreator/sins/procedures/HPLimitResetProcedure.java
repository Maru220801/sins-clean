package net.mcreator.sins.procedures;

import org.checkerframework.checker.units.qual.t;

import net.neoforged.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.api.distmarker.Dist;

import javax.annotation.Nullable;

@EventBusSubscriber(Dist.DEDICATED_SERVER)
public class HPLimitResetProcedure {
	@SubscribeEvent
	public static void init(FMLDedicatedServerSetupEvent event) {
		execute();
	}

	public static void execute() {
		execute(null);
	}

	private static void execute(@Nullable Event event) {
		try {
			// 1) Берём сам атрибут из холдера
			net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute> holder = net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH;
			net.minecraft.world.entity.ai.attributes.Attribute attr = holder.value();
			// 2) Проверяем, что это RangedAttribute и меняем ему maxValue рефлексией
			if (attr instanceof net.minecraft.world.entity.ai.attributes.RangedAttribute) {
				net.minecraft.world.entity.ai.attributes.RangedAttribute ra = (net.minecraft.world.entity.ai.attributes.RangedAttribute) attr;
				java.lang.reflect.Field f;
				try {
					f = net.minecraft.world.entity.ai.attributes.RangedAttribute.class.getDeclaredField("maxValue");
				} catch (NoSuchFieldException e) {
					// Фолбэк: ищем поле типа double с именем, содержащим "max"
					f = null;
					for (java.lang.reflect.Field ff : net.minecraft.world.entity.ai.attributes.RangedAttribute.class.getDeclaredFields()) {
						if (ff.getType() == double.class && ff.getName().toLowerCase().contains("max")) {
							f = ff;
							break;
						}
					}
					if (f == null)
						throw e;
				}
				f.setAccessible(true);
				f.set(ra, 4096.0D); // твой новый лимит
			}
		} catch (Throwable t) {
			System.err.println("Failed to raise MAX_HEALTH cap: " + t);
		}
	}
}