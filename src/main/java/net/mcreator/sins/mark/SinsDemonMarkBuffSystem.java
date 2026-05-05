package net.mcreator.sins.mark;

import virtuoel.pehkui.api.ScaleOperations;
import virtuoel.pehkui.api.ScaleTypes;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;

@EventBusSubscriber(modid = SinsMod.MODID)
public class SinsDemonMarkBuffSystem {

    // Attribute modifier IDs
    private static final ResourceLocation MOD_DMG   = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "mark_dmg_mul_total");
    private static final ResourceLocation MOD_ASPD  = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "mark_atkspd_mul_total");
    private static final ResourceLocation MOD_SPEED = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "mark_movespd_mul_total");

    // BASE value keys (хранят оригинальные значения БЕЗ бонусов)
    private static final String K_MAGIC_BASE = "sins_mark_magic_base";
    private static final String K_MANA_BASE  = "sins_mark_mana_base";
    private static final String K_MREG_BASE  = "sins_mark_mreg_base";
    
    // Флаг что баффы активны
    private static final String K_BUFF_ACTIVE = "sins_mark_buff_active";
    
    // Последние применённые множители (для проверки изменений)
    private static final String K_LAST_MAGIC_MULT = "sins_mark_last_magic_mult";
    private static final String K_LAST_MANA_MULT  = "sins_mark_last_mana_mult";
    private static final String K_LAST_MREG_MULT  = "sins_mark_last_mreg_mult";

    @SubscribeEvent
    public static void onTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer sp)) return;

        SinsModVariables.PlayerVariables v = sp.getData(SinsModVariables.PLAYER_VARIABLES);

        boolean apply = ((int) v.Demon == 1)
                && v.DmStage > 0
                && v.DmCd <= 0
                && v.DemonMark > 0;

        if (!apply) {
            clearAllBuffs(sp, v);
            return;
        }

        double P = v.DemonMark;
        int form = formOfP(P);
        double within = withinForm(P);

        // Multipliers (ADD_MULTIPLIED_TOTAL)
        double dmg  = baseByForm(form, 0.15, 0.35, 0.60, 0.90) + within * 0.15;
        double aspd = baseByForm(form, 0.10, 0.20, 0.30, 0.45) + within * 0.10;
        double mspd = baseByForm(form, 0.15, 0.30, 0.45, 0.60) + within * 0.10;

        applyMulTotal(sp.getAttribute(Attributes.ATTACK_DAMAGE), MOD_DMG, dmg);
        applyMulTotal(sp.getAttribute(Attributes.ATTACK_SPEED), MOD_ASPD, aspd);
        applyMulTotal(sp.getAttribute(Attributes.MOVEMENT_SPEED), MOD_SPEED, mspd);

        // Pehkui DEFENSE
        float defBonus = (float) (baseByForm(form, 0.10, 0.25, 0.45, 0.70) + within * 0.10);
        applyPehkuiDefense(sp, v, defBonus);

        // Variable multipliers
        double magicMult = dmg;
        double manaMult = baseByForm(form, 0.10, 0.20, 0.35, 0.50) + within * 0.10;
        double mregMult = baseByForm(form, 0.15, 0.30, 0.45, 0.60) + within * 0.10;

        applyMagicBonus(sp, v, magicMult);
        applyManaBonus(sp, v, manaMult);
        applyManaRegenBonus(sp, v, mregMult);
    }

    // ==================== CLEAR ALL ====================
    
    public static void clearAllBuffs(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
        clearAttributes(sp);
        applyPehkuiDefense(sp, v, 0.0f);
        removeMagicBonus(sp, v);
        removeManaBonus(sp, v);
        removeManaRegenBonus(sp, v);
        
        sp.getPersistentData().putBoolean(K_BUFF_ACTIVE, false);
    }
    
    /**
     * Вызывается при смерти — полный сброс к базовым значениям
     */
    public static void forceResetOnDeath(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
        // Восстанавливаем базовые значения если они были сохранены
        if (sp.getPersistentData().getBoolean(K_BUFF_ACTIVE)) {
            if (sp.getPersistentData().contains(K_MAGIC_BASE)) {
                v.MagicPower = sp.getPersistentData().getDouble(K_MAGIC_BASE);
            }
            if (sp.getPersistentData().contains(K_MANA_BASE)) {
                v.max_mana = sp.getPersistentData().getDouble(K_MANA_BASE);
            }
            if (sp.getPersistentData().contains(K_MREG_BASE)) {
                v.ManaRegen = sp.getPersistentData().getDouble(K_MREG_BASE);
            }
            v.markSyncDirty();
        }
        
        // Очищаем все данные
        clearAttributes(sp);
        
        sp.getPersistentData().remove(K_MAGIC_BASE);
        sp.getPersistentData().remove(K_MANA_BASE);
        sp.getPersistentData().remove(K_MREG_BASE);
        sp.getPersistentData().remove(K_LAST_MAGIC_MULT);
        sp.getPersistentData().remove(K_LAST_MANA_MULT);
        sp.getPersistentData().remove(K_LAST_MREG_MULT);
        sp.getPersistentData().putBoolean(K_BUFF_ACTIVE, false);
    }

    // ==================== PEHKUI DEFENSE ====================

    private static void applyPehkuiDefense(ServerPlayer sp, SinsModVariables.PlayerVariables v, float markDefBonus) {
        float target = (float) (1.0 + v.Resistans) + markDefBonus;
        ScaleTypes.DEFENSE.getScaleData(sp).setTargetScale(
            (float) ScaleOperations.SET.applyAsDouble(
                ScaleTypes.DEFENSE.getScaleData(sp).getTargetScale(),
                target
            )
        );
    }

    // ==================== ATTRIBUTES ====================

    private static void clearAttributes(ServerPlayer sp) {
        remove(sp.getAttribute(Attributes.ATTACK_DAMAGE), MOD_DMG);
        remove(sp.getAttribute(Attributes.ATTACK_SPEED), MOD_ASPD);
        remove(sp.getAttribute(Attributes.MOVEMENT_SPEED), MOD_SPEED);
    }

    private static void remove(AttributeInstance inst, ResourceLocation id) {
        if (inst == null) return;
        if (inst.getModifier(id) != null) inst.removeModifier(id);
    }

    private static void applyMulTotal(AttributeInstance inst, ResourceLocation id, double mult) {
        if (inst == null) return;
        if (inst.getModifier(id) != null) inst.removeModifier(id);
        if (mult <= 0) return;

        AttributeModifier m = new AttributeModifier(id, mult, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        inst.addTransientModifier(m);
    }

    // ==================== MAGIC POWER ====================

    private static void applyMagicBonus(ServerPlayer sp, SinsModVariables.PlayerVariables v, double mult) {
        boolean wasActive = sp.getPersistentData().getBoolean(K_BUFF_ACTIVE);
        double lastMult = sp.getPersistentData().getDouble(K_LAST_MAGIC_MULT);
        
        // Если баффы не были активны — сохраняем текущее значение как базу
        if (!wasActive || !sp.getPersistentData().contains(K_MAGIC_BASE)) {
            sp.getPersistentData().putDouble(K_MAGIC_BASE, v.MagicPower);
            sp.getPersistentData().putBoolean(K_BUFF_ACTIVE, true);
        }
        
        // Применяем бонус только если множитель изменился
        if (Math.abs(mult - lastMult) > 0.001) {
            double base = sp.getPersistentData().getDouble(K_MAGIC_BASE);
            v.MagicPower = base * (1.0 + mult);
            sp.getPersistentData().putDouble(K_LAST_MAGIC_MULT, mult);
            v.markSyncDirty();
        }
    }

    private static void removeMagicBonus(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
        if (sp.getPersistentData().contains(K_MAGIC_BASE)) {
            double base = sp.getPersistentData().getDouble(K_MAGIC_BASE);
            v.MagicPower = base;
            sp.getPersistentData().remove(K_MAGIC_BASE);
            sp.getPersistentData().remove(K_LAST_MAGIC_MULT);
            v.markSyncDirty();
        }
    }

    // ==================== MAX MANA ====================

    private static void applyManaBonus(ServerPlayer sp, SinsModVariables.PlayerVariables v, double mult) {
        boolean wasActive = sp.getPersistentData().getBoolean(K_BUFF_ACTIVE);
        double lastMult = sp.getPersistentData().getDouble(K_LAST_MANA_MULT);
        
        if (!wasActive || !sp.getPersistentData().contains(K_MANA_BASE)) {
            sp.getPersistentData().putDouble(K_MANA_BASE, v.max_mana);
            sp.getPersistentData().putBoolean(K_BUFF_ACTIVE, true);
        }
        
        if (Math.abs(mult - lastMult) > 0.001) {
            double base = sp.getPersistentData().getDouble(K_MANA_BASE);
            v.max_mana = base * (1.0 + mult);
            sp.getPersistentData().putDouble(K_LAST_MANA_MULT, mult);
            v.markSyncDirty();
        }
    }

    private static void removeManaBonus(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
        if (sp.getPersistentData().contains(K_MANA_BASE)) {
            double base = sp.getPersistentData().getDouble(K_MANA_BASE);
            v.max_mana = base;
            sp.getPersistentData().remove(K_MANA_BASE);
            sp.getPersistentData().remove(K_LAST_MANA_MULT);
            v.markSyncDirty();
        }
    }

    // ==================== MANA REGEN ====================

    private static void applyManaRegenBonus(ServerPlayer sp, SinsModVariables.PlayerVariables v, double mult) {
        boolean wasActive = sp.getPersistentData().getBoolean(K_BUFF_ACTIVE);
        double lastMult = sp.getPersistentData().getDouble(K_LAST_MREG_MULT);
        
        if (!wasActive || !sp.getPersistentData().contains(K_MREG_BASE)) {
            sp.getPersistentData().putDouble(K_MREG_BASE, v.ManaRegen);
            sp.getPersistentData().putBoolean(K_BUFF_ACTIVE, true);
        }
        
        if (Math.abs(mult - lastMult) > 0.001) {
            double base = sp.getPersistentData().getDouble(K_MREG_BASE);
            v.ManaRegen = base * (1.0 + mult);
            sp.getPersistentData().putDouble(K_LAST_MREG_MULT, mult);
            v.markSyncDirty();
        }
    }

    private static void removeManaRegenBonus(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
        if (sp.getPersistentData().contains(K_MREG_BASE)) {
            double base = sp.getPersistentData().getDouble(K_MREG_BASE);
            v.ManaRegen = base;
            sp.getPersistentData().remove(K_MREG_BASE);
            sp.getPersistentData().remove(K_LAST_MREG_MULT);
            v.markSyncDirty();
        }
    }

    // ==================== FORM HELPERS ====================

    private static int formOfP(double P) {
        if (P <= 0) return 0;
        if (P < SinsDemonMarkSystem.S1_MAX) return 1;
        if (P < SinsDemonMarkSystem.S2_MAX) return 2;
        if (P < SinsDemonMarkSystem.S3_MAX) return 3;
        return 4;
    }

    private static double withinForm(double P) {
        int f = formOfP(P);
        if (f <= 0) return 0;

        double min = (f == 1) ? 0.0 : (f == 2) ? SinsDemonMarkSystem.S1_MAX : (f == 3) ? SinsDemonMarkSystem.S2_MAX : SinsDemonMarkSystem.S3_MAX;
        double max = (f == 1) ? SinsDemonMarkSystem.S1_MAX : (f == 2) ? SinsDemonMarkSystem.S2_MAX : (f == 3) ? SinsDemonMarkSystem.S3_MAX : SinsDemonMarkSystem.S4_MAX;

        if (max <= min) return 0;
        return Mth.clamp((P - min) / (max - min), 0.0, 1.0);
    }

    private static double baseByForm(int form, double s1, double s2, double s3, double s4) {
        return switch (form) {
            case 1 -> s1;
            case 2 -> s2;
            case 3 -> s3;
            default -> s4;
        };
    }
}