package net.mcreator.sins.client.gui;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.sins.world.inventory.StatHudMenu;
import net.mcreator.sins.procedures.*;
import net.mcreator.sins.network.StatHudButtonMessage;
import net.mcreator.sins.init.SinsModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class StatHudScreen extends AbstractContainerScreen<StatHudMenu> implements SinsModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private ImageButton imagebutton_plus3;
	private ImageButton imagebutton_plus31;
	private ImageButton imagebutton_133ae50ba0a55e90e5f95654434210ac;
	private ImageButton imagebutton_plus35;
	private ImageButton imagebutton_playerbutton7;

	// Переменные для анимации
	private long animationStartTime = 0;
	private float animationProgress = 0.0f;
	private static final float ANIMATION_DURATION = 300.0f; // миллисекунды

	public StatHudScreen(StatHudMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 176;
		this.imageHeight = 166;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	// Easing функция - плавное появление с небольшим "отскоком"
	private float easeOutBack(float t) {
		float c1 = 1.70158f;
		float c3 = c1 + 1;
		return 1 + c3 * (float) Math.pow(t - 1, 3) + c1 * (float) Math.pow(t - 1, 2);
	}

	// Простая плавная функция
	private float easeOutCubic(float t) {
		return 1 - (float) Math.pow(1 - t, 3);
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		// Расчёт прогресса анимации
		long currentTime = System.currentTimeMillis();
		float rawProgress = Math.min((currentTime - animationStartTime) / ANIMATION_DURATION, 1.0f);
		animationProgress = easeOutBack(rawProgress);

		float scale = animationProgress;
		float alpha = easeOutCubic(rawProgress);

		// Применяем трансформации
		guiGraphics.pose().pushPose();

		// Центр экрана для масштабирования
		int centerX = this.width / 2;
		int centerY = this.height / 2;

		guiGraphics.pose().translate(centerX, centerY, 0);
		guiGraphics.pose().scale(scale, scale, 1.0f);
		guiGraphics.pose().translate(-centerX, -centerY, 0);

		// Устанавливаем прозрачность
		RenderSystem.enableBlend();
		RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, alpha);

		super.render(guiGraphics, mouseX, mouseY, partialTicks);

		if (TestProcedure.execute(entity) instanceof LivingEntity livingEntity) {
			SinsModScreens.renderEntityInInventoryFollowsAngle(guiGraphics, this.leftPos + -78, this.topPos + 87, 45, 0f + (float) Math.atan((this.leftPos + -78 - mouseX) / 40.0), (float) Math.atan((this.topPos + 38 - mouseY) / 40.0), livingEntity);
		}

		this.renderTooltip(guiGraphics, mouseX, mouseY);

		RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
		RenderSystem.disableBlend();

		guiGraphics.pose().popPose();
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(ResourceLocation.parse("sins:textures/screens/intstat3.png"), this.leftPos + -189, this.topPos + -131, 0, 0, 559, 421, 559, 421);
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, INVHealthProcedure.execute(entity), 233, 73, -1, false);
		guiGraphics.drawString(this.font, INDSpeedProcedure.execute(entity), 233, 117, -1, false);
		guiGraphics.drawString(this.font, INDResistenceProcedure.execute(entity), 233, 84, -1, false);
		guiGraphics.drawString(this.font, MaxmanaProcedure.execute(entity), 233, 129, -1, false);
		guiGraphics.drawString(this.font, INDSpeedAttackProcedure.execute(entity), 233, 106, -1, false);
		guiGraphics.drawString(this.font, INDMagicPowerProcedure.execute(entity), 233, 143, -1, false);
		guiGraphics.drawString(this.font, IndStrengthProcedure.execute(entity), 233, 95, -1, false);
		if (HumanShowProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.sins.stat_hud.label_human"), 227, -2, -1, false);
		if (DemonShowProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.sins.stat_hud.label_demon"), 227, -2, -1, false);
		if (GodlessShowProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.sins.stat_hud.label_godless"), 227, -2, -1, false);
		if (FairyShowProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.sins.stat_hud.label_fairy"), 227, -2, -1, false);
		if (GiantShowProcedure.execute(entity))
			guiGraphics.drawString(this.font, Component.translatable("gui.sins.stat_hud.label_giant"), 227, -2, -1, false);
		guiGraphics.drawString(this.font, INDstatProcedure.execute(entity), -6, 79, -12829636, false);
		guiGraphics.drawString(this.font, INDManaregenerationProcedure.execute(entity), 233, 158, -1, false);
		guiGraphics.drawString(this.font, INDMeditationProcedure.execute(entity), 29, 104, -1, false);
	}

	@Override
	public void init() {
		super.init();

		// Запуск анимации при открытии
		animationStartTime = System.currentTimeMillis();
		animationProgress = 0.0f;

		imagebutton_plus3 = new ImageButton(this.leftPos + -39, this.topPos + 123, 22, 21, new WidgetSprites(ResourceLocation.parse("sins:textures/screens/playerbutton7.png"), ResourceLocation.parse("sins:textures/screens/playerbutton7.png")), e -> {
			int x = StatHudScreen.this.x;
			int y = StatHudScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new StatHudButtonMessage(0, x, y, z));
				StatHudButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_plus3);
		imagebutton_plus31 = new ImageButton(this.leftPos + -39, this.topPos + 143, 22, 21, new WidgetSprites(ResourceLocation.parse("sins:textures/screens/playerbutton7.png"), ResourceLocation.parse("sins:textures/screens/playerbutton7.png")),
				e -> {
					int x = StatHudScreen.this.x;
					int y = StatHudScreen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new StatHudButtonMessage(1, x, y, z));
						StatHudButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_plus31);
		imagebutton_133ae50ba0a55e90e5f95654434210ac = new ImageButton(this.leftPos + -39, this.topPos + 101, 22, 21,
				new WidgetSprites(ResourceLocation.parse("sins:textures/screens/playerbutton7.png"), ResourceLocation.parse("sins:textures/screens/playerbutton7.png")), e -> {
					int x = StatHudScreen.this.x;
					int y = StatHudScreen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new StatHudButtonMessage(2, x, y, z));
						StatHudButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_133ae50ba0a55e90e5f95654434210ac);
		imagebutton_plus35 = new ImageButton(this.leftPos + 29, this.topPos + 133, 22, 21, new WidgetSprites(ResourceLocation.parse("sins:textures/screens/playerbutton7.png"), ResourceLocation.parse("sins:textures/screens/playerbutton7.png")), e -> {
			int x = StatHudScreen.this.x;
			int y = StatHudScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new StatHudButtonMessage(3, x, y, z));
				StatHudButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_plus35);
		imagebutton_playerbutton7 = new ImageButton(this.leftPos + -39, this.topPos + 163, 22, 21,
				new WidgetSprites(ResourceLocation.parse("sins:textures/screens/playerbutton7.png"), ResourceLocation.parse("sins:textures/screens/playerbutton7.png")), e -> {
					int x = StatHudScreen.this.x;
					int y = StatHudScreen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new StatHudButtonMessage(4, x, y, z));
						StatHudButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
				guiGraphics.blit(sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_playerbutton7);
	}
}