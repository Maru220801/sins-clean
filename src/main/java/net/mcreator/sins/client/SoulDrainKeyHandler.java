package net.mcreator.sins.client;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.duel.SoulDrainDuel;
import net.mcreator.sins.network.SoulDrainQTEPressPacket;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

@OnlyIn(Dist.CLIENT)
@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public class SoulDrainKeyHandler {

    @SubscribeEvent
    public static void onKeyPress(InputEvent.Key event) {
        if (!SoulDrainClientState.canPressKeys()) return;
        if (event.getAction() != GLFW.GLFW_PRESS) return;

        SoulDrainDuel.QTEKey pressedKey = mapKey(event.getKey());
        if (pressedKey == null) return;

        // Отправляем на сервер с флагом isCaster
        PacketDistributor.sendToServer(new SoulDrainQTEPressPacket(
            pressedKey.ordinal(),
            SoulDrainClientState.isCaster
        ));

        // Мгновенный фидбэк
        if (pressedKey == SoulDrainClientState.currentKey) {
            SoulDrainClientState.onCorrectPress();
        } else {
            SoulDrainClientState.onWrongPress();
        }
    }

    private static SoulDrainDuel.QTEKey mapKey(int glfwKey) {
        return switch (glfwKey) {
            case GLFW.GLFW_KEY_W -> SoulDrainDuel.QTEKey.W;
            case GLFW.GLFW_KEY_A -> SoulDrainDuel.QTEKey.A;
            case GLFW.GLFW_KEY_S -> SoulDrainDuel.QTEKey.S;
            case GLFW.GLFW_KEY_D -> SoulDrainDuel.QTEKey.D;
            default -> null;
        };
    }
}