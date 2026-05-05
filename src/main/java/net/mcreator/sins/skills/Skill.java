package net.mcreator.sins.skills;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;

import java.util.Set;

public class Skill {

	public static class SkillContext {
		public final LevelAccessor world;
		public final Entity entity;
		public final double x, y, z;
		public final int level;
		public final int holdTicks;

		public SkillContext(LevelAccessor world, double x, double y, double z, Entity entity, int level, int holdTicks) {
			this.world = world;
			this.x = x;
			this.y = y;
			this.z = z;
			this.entity = entity;
			this.level = level;
			this.holdTicks = holdTicks;
		}

		public Player asPlayer() {
			return entity instanceof Player p ? p : null;
		}
	}

	@FunctionalInterface public interface UseAction { void execute(SkillContext ctx); }
	@FunctionalInterface public interface TickAction { void execute(SkillContext ctx); }
	@FunctionalInterface public interface SimpleAction { void execute(Entity entity); }

	private final int id;
	private final String stringId;
	private final String name;
	private final String description;
	private final String race;
	private final String category;
	private final int position;
	private final int worldX;
	private final int worldY;
	private final boolean center;
	private final int manaCost;
	private final int cooldownTicks;
	private final int maxLevel;
	private final int upgradeCost;
	private final int color;
	private final boolean passive;
	private final String requiredSkillId;
	private final int requiredSkillLevel;
	private final boolean legacy;
	private final boolean checked;
	private final int castTimeTicks;
	private final boolean interruptOnRelease;
	private final boolean interruptOnDamage;
	private final boolean showCastBar;
	private final boolean showHoldTimer;
	private final ResourceLocation icon;
	private final Set<String> tags;
	private final UseAction onUse;
	private final TickAction onHold;
	private final TickAction onRelease;
	private final float holdSpeedModifier;
	private final int manaPerTick;
	private final float damageCancelThreshold;
	private final boolean overcharge;
	private final int maxHoldTicks;

	private Skill(Builder b) {
		this.id = b.id;
		this.stringId = b.stringId;
		this.name = b.name;
		this.description = b.description;
		this.race = b.race;
		this.category = b.category;
		this.position = b.position;
		this.worldX = b.worldX;
		this.worldY = b.worldY;
		this.center = b.center;
		this.manaCost = b.manaCost;
		this.cooldownTicks = b.cooldownTicks;
		this.maxLevel = b.maxLevel;
		this.upgradeCost = b.upgradeCost;
		this.color = b.color;
		this.passive = b.passive;
		this.requiredSkillId = b.requiredSkillId;
		this.requiredSkillLevel = b.requiredSkillLevel;
		this.legacy = b.legacy;
		this.checked = b.checked;
		this.castTimeTicks = b.castTimeTicks;
		this.interruptOnRelease = b.interruptOnRelease;
		this.interruptOnDamage = b.interruptOnDamage;
		this.showCastBar = b.showCastBar;
		this.showHoldTimer = b.showHoldTimer;
		this.onUse = b.onUse;
		this.onHold = b.onHold;
		this.onRelease = b.onRelease;
		this.tags = b.tags;
		this.holdSpeedModifier = b.holdSpeedModifier;
		this.manaPerTick = b.manaPerTick;
		this.damageCancelThreshold = b.damageCancelThreshold;
		this.overcharge = b.overcharge;
		this.maxHoldTicks = Math.max(1, b.maxHoldTicks);

		this.icon = b.icon != null ? b.icon
			: ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "textures/gui/" + stringId + ".png");
	}

	public int id() { return id; }
	public String stringId() { return stringId; }
	public String name() { return name; }
	public String description() { return description; }
	public String race() { return race; }
	public String category() { return category; }
	public int position() { return position; }
	public int worldX() { return worldX; }
	public int worldY() { return worldY; }
	public boolean isCenter() { return center; }
	public int manaCost() { return manaCost; }
	public int cooldown() { return cooldownTicks; }
	public int maxLevel() { return maxLevel; }
	public int upgradeCost() { return upgradeCost; }
	public int color() { return color; }
	public boolean isPassive() { return passive; }
	public String requiredSkillId() { return requiredSkillId; }
	public int requiredSkillLevel() { return requiredSkillLevel; }
	public boolean legacy() { return legacy; }
	public boolean checked() { return checked; }
	public int castTimeTicks() { return castTimeTicks; }
	public boolean hasCastTime() { return castTimeTicks > 0; }
	public boolean interruptOnRelease() { return interruptOnRelease; }
	public boolean interruptOnDamage() { return interruptOnDamage; }
	public boolean showCastBar() { return showCastBar; }
	public boolean showHoldTimer() { return showHoldTimer; }
	public ResourceLocation icon() { return icon; }
	public boolean hasOnUse() { return onUse != null; }
	public boolean hasOnHold() { return onHold != null; }
	public boolean hasOnRelease() { return onRelease != null; }
	public Set<String> tags() { return tags; }
	public boolean hasTag(String tag) { return tags != null && tags.contains(tag); }
	public float getHoldSpeedModifier() { return holdSpeedModifier; }
	public int getManaPerTick() { return manaPerTick; }
	public float getDamageCancelThreshold() { return damageCancelThreshold; }
	public boolean hasOvercharge() { return overcharge; }
	public int maxHoldTicks() { return maxHoldTicks; }

	public int getEffectiveManaCost(Entity entity) {
		return MagicScaling.scaleManaCost(manaCost, entity);
	}

	public int getEffectiveCooldownTicks(Entity entity) {
		return MagicScaling.scaleCooldownTicks(cooldownTicks, entity);
	}

	public int getEffectiveCastTimeTicks(Entity entity) {
		return MagicScaling.scaleCastTimeTicks(castTimeTicks, entity);
	}

	public int getLevel(Player p) {
		if (p == null) return 0;
		if (center) {
			if ("any".equals(race)) return 1;
			var vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
			boolean hasRace = switch (race) {
				case "demon" -> vars.Demon >= 1;
				case "god" -> vars.Godless >= 1 || vars.Grace >= 1;
				case "human" -> vars.Human >= 1;
				case "fairy" -> vars.Fairy >= 1;
				case "giant" -> vars.Giant >= 1;
				default -> false;
			};
			return hasRace ? 1 : 0;
		}
		return SkillData.getLevel(p.getData(SinsModVariables.PLAYER_VARIABLES), stringId);
	}

	public void setLevel(Player p, int level) {
		if (p == null) return;
		var vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
		SkillData.setLevel(vars, stringId, Math.max(0, level));
		vars.markSyncDirty();
	}

	public boolean isUnlockedFor(Player p) {
		if (p == null) return false;
		if (center) return getLevel(p) > 0;
		if (requiredSkillId == null || requiredSkillId.isEmpty()) return true;
		Skill req = SkillRegistry.getByStringId(requiredSkillId);
		return req == null || req.getLevel(p) >= Math.max(1, requiredSkillLevel);
	}

	public boolean canUpgrade(Player p) {
		if (p == null || center || !isUnlockedFor(p) || getLevel(p) >= maxLevel) return false;
		return (int) p.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= upgradeCost;
	}

	public int getCooldown(Player p) {
		return p == null ? 0 : SkillCooldownData.getCooldown(p.getData(SinsModVariables.PLAYER_VARIABLES), stringId);
	}

	public void setCooldown(Player p, int ticks) {
		if (p == null) return;
		var vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
		SkillCooldownData.setCooldown(vars, stringId, Math.max(0, ticks));
		vars.markSyncDirty();
	}

	private boolean passesBaseChecks(Entity entity, boolean withResourcesAndCd) {
		if (entity == null) return false;
		if (legacy || !checked) return true;

		if (entity instanceof Player p) {
			if (center || getLevel(p) <= 0) return false;
		}

		var vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);

		if (!"any".equals(race)) {
			boolean ok = switch (race) {
				case "demon" -> vars.Demon >= 1;
				case "human" -> vars.Human >= 1;
				case "fairy" -> vars.Fairy >= 1;
				case "god" -> vars.Godless >= 1 || vars.Grace >= 1;
				case "giant" -> vars.Giant >= 1;
				default -> false;
			};
			if (!ok) return false;
		}

		if (withResourcesAndCd) {
			// Для hold-скиллов проверяем, что хватает хотя бы на 1 тик удержания
			int manaNeed = (hasOnHold() || hasOnRelease())
				? MagicScaling.scaleManaCost(manaPerTick > 0 ? manaPerTick : manaCost, entity)
				: getEffectiveManaCost(entity);

			if (manaNeed > 0 && vars.Minmana < manaNeed) return false;
			if (entity instanceof Player p && getCooldown(p) > 0) return false;
		}

		return true;
	}

	public boolean canUse(Entity entity) {
		return passesBaseChecks(entity, true);
	}

	public boolean canHoldOrRelease(Entity entity) {
		return passesBaseChecks(entity, false);
	}

	public void use(LevelAccessor world, Entity entity) {
		if (onUse == null || !canUse(entity)) return;

		int lvl = entity instanceof Player p ? getLevel(p) : 0;
		onUse.execute(new SkillContext(world, entity.getX(), entity.getY(), entity.getZ(), entity, lvl, 0));

		if (checked && entity instanceof Player p && !world.isClientSide()) {
			var vars = p.getData(SinsModVariables.PLAYER_VARIABLES);

			boolean isHoldType = hasOnHold() || hasOnRelease();
			int effectiveMana = getEffectiveManaCost(entity);
			int effectiveCd = getEffectiveCooldownTicks(entity);

			// Для hold-скиллов мана теперь уходит в SkillHoldManager каждый тик
			if (!isHoldType && effectiveMana > 0) {
				vars.Minmana = Math.max(0, vars.Minmana - effectiveMana);
			}

			// Для hold-скиллов cooldown ставим на release, а не на press/use
			if (!isHoldType && effectiveCd > 0) {
				SkillCooldownData.setCooldown(vars, stringId, effectiveCd);
			}

			vars.markSyncDirty();
		}
	}

	public void hold(LevelAccessor world, Entity entity) {
		if (onHold == null || (checked && !canHoldOrRelease(entity))) return;

		int lvl = entity instanceof Player p ? getLevel(p) : 0;
		int ht = (SkillHoldManager.isHolding(entity) && stringId.equals(SkillHoldManager.getHoldingSkillId(entity)))
			? SkillHoldManager.getHoldingTicks(entity)
			: 0;

		onHold.execute(new SkillContext(world, entity.getX(), entity.getY(), entity.getZ(), entity, lvl, ht));
	}

	public void release(LevelAccessor world, Entity entity) {
		if (onRelease == null || (checked && !canHoldOrRelease(entity))) return;

		int lvl = entity instanceof Player p ? getLevel(p) : 0;
		int ht = (SkillHoldManager.isHolding(entity) && stringId.equals(SkillHoldManager.getHoldingSkillId(entity)))
			? SkillHoldManager.getHoldingTicks(entity)
			: 0;

		onRelease.execute(new SkillContext(world, entity.getX(), entity.getY(), entity.getZ(), entity, lvl, ht));

		if (checked && entity instanceof Player p && !world.isClientSide()) {
			var vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
			int effectiveCd = getEffectiveCooldownTicks(entity);

			// Для hold-скиллов мана уже списана per tick, тут только cooldown
			if ((hasOnHold() || hasOnRelease())) {
				if (effectiveCd > 0) SkillCooldownData.setCooldown(vars, stringId, effectiveCd);
			} else if (!hasOnUse()) {
				// Старый fallback для non-hold release-only
				int effectiveMana = getEffectiveManaCost(entity);
				if (effectiveMana > 0) vars.Minmana = Math.max(0, vars.Minmana - effectiveMana);
				if (effectiveCd > 0) SkillCooldownData.setCooldown(vars, stringId, effectiveCd);
			}

			vars.markSyncDirty();
		}
	}

	public static class Builder {
		private final String stringId;
		private final int id;
		private String name = "";
		private String description = "";
		private String race = "any";
		private String category = "general";
		private int position = 0;
		private int worldX = 0;
		private int worldY = 0;
		private boolean center = false;
		private int manaCost = 0;
		private int cooldownTicks = 0;
		private int maxLevel = 3;
		private int upgradeCost = 10;
		private int color = 0x777777;
		private boolean passive = false;
		private String requiredSkillId = null;
		private int requiredSkillLevel = 1;
		private boolean legacy = false;
		private boolean checked = true;
		private int castTimeTicks = 0;
		private boolean interruptOnRelease = false;
		private boolean interruptOnDamage = false;
		private boolean showCastBar = false;
		private boolean showHoldTimer = false;
		private ResourceLocation icon = null;
		private Set<String> tags = Set.of();
		private UseAction onUse = null;
		private TickAction onHold = null;
		private TickAction onRelease = null;
		private float holdSpeedModifier = 0.0f;
		private int manaPerTick = 0;
		private float damageCancelThreshold = -1.0f;
		private boolean overcharge = false;
		private int maxHoldTicks = 60;

		public Builder(String stringId, int id) { this.stringId = stringId; this.id = id; }
		public Builder name(String v) { this.name = v; return this; }
		public Builder description(String v) { this.description = v; return this; }
		public Builder race(String v) { this.race = v; return this; }
		public Builder category(String v) { this.category = v; return this; }
		public Builder position(int v) { this.position = v; return this; }
		public Builder x(int v) { this.worldX = v; return this; }
		public Builder y(int v) { this.worldY = v; return this; }
		public Builder center(boolean v) { this.center = v; return this; }
		public Builder mana(int v) { this.manaCost = v; return this; }
		public Builder cooldown(int v) { this.cooldownTicks = v; return this; }
		public Builder maxLevel(int v) { this.maxLevel = v; return this; }
		public Builder upgradeCost(int v) { this.upgradeCost = v; return this; }
		public Builder color(int v) { this.color = v; return this; }
		public Builder passive(boolean v) { this.passive = v; return this; }
		public Builder icon(ResourceLocation v) { this.icon = v; return this; }
		public Builder requires(String s, int l) { this.requiredSkillId = s; this.requiredSkillLevel = l; return this; }
		public Builder legacy() { this.legacy = true; return this; }
		public Builder checked(boolean v) { this.checked = v; return this; }
		public Builder castTime(int t) { this.castTimeTicks = Math.max(0, t); return this; }
		public Builder interruptOnRelease(boolean v) { this.interruptOnRelease = v; return this; }
		public Builder interruptOnDamage(boolean v) { this.interruptOnDamage = v; return this; }
		public Builder showCastBar(boolean v) { this.showCastBar = v; return this; }
		public Builder showHoldTimer(boolean v) { this.showHoldTimer = v; return this; }
		public Builder cancelOnRelease() { this.interruptOnRelease = true; return this; }
		public Builder cancelOnDamage() { this.interruptOnDamage = true; return this; }
		public Builder castBar() { this.showCastBar = true; return this; }
		public Builder holdTimer() { this.showHoldTimer = true; return this; }
		public Builder tags(String... t) { this.tags = Set.of(t); return this; }
		public Builder onUse(UseAction a) { this.onUse = a; return this; }
		public Builder onHold(TickAction a) { this.onHold = a; return this; }
		public Builder onRelease(TickAction a) { this.onRelease = a; return this; }
		public Builder holdSpeedModifier(float v) { this.holdSpeedModifier = v; return this; }
		public Builder manaPerTick(int v) { this.manaPerTick = v; return this; }
		public Builder damageCancelThreshold(float v) { this.damageCancelThreshold = v; return this; }
		public Builder overcharge(boolean v) { this.overcharge = v; return this; }
		public Builder maxHoldTicks(int v) { this.maxHoldTicks = Math.max(1, v); return this; }
		public Skill build() { return new Skill(this); }
	}

	public static final class SkillData {
		private SkillData() {}
		public static int getLevel(SinsModVariables.PlayerVariables vars, String id) {
			if (vars.SkillData == null || vars.SkillData.isEmpty()) return 0;
			for (String e : vars.SkillData.split(";")) {
				if (e.isEmpty()) continue;
				String[] kv = e.split(":");
				if (kv.length == 2 && kv[0].equals(id)) try { return Integer.parseInt(kv[1]); } catch (Exception ignored) {}
			}
			return 0;
		}
		public static void setLevel(SinsModVariables.PlayerVariables vars, String id, int l) {
			String raw = vars.SkillData;
			StringBuilder out = new StringBuilder();
			boolean rep = false;
			if (raw != null && !raw.isEmpty()) {
				for (String e : raw.split(";")) {
					if (e.isEmpty()) continue;
					String[] kv = e.split(":");
					if (kv.length != 2) continue;
					if (kv[0].equals(id)) {
						out.append(id).append(":").append(l).append(";");
						rep = true;
					} else out.append(kv[0]).append(":").append(kv[1]).append(";");
				}
			}
			if (!rep) out.append(id).append(":").append(l).append(";");
			vars.SkillData = out.toString();
		}
	}

	public static final class SkillCooldownData {
		private SkillCooldownData() {}

		public static int getCooldown(SinsModVariables.PlayerVariables vars, String id) {
			if (vars.SkillCooldownData == null || vars.SkillCooldownData.isEmpty()) return 0;
			for (String e : vars.SkillCooldownData.split(";")) {
				if (e.isEmpty()) continue;
				String[] kv = e.split(":");
				if (kv.length == 2 && kv[0].equals(id)) try { return Integer.parseInt(kv[1]); } catch (Exception ignored) {}
			}
			return 0;
		}

		public static void setCooldown(SinsModVariables.PlayerVariables vars, String id, int cd) {
			String raw = vars.SkillCooldownData;
			StringBuilder out = new StringBuilder();
			boolean rep = false;
			if (raw != null && !raw.isEmpty()) {
				for (String e : raw.split(";")) {
					if (e.isEmpty()) continue;
					String[] kv = e.split(":");
					if (kv.length != 2) continue;
					if (kv[0].equals(id)) { out.append(id).append(":").append(cd).append(";"); rep = true; }
					else out.append(kv[0]).append(":").append(kv[1]).append(";");
				}
			}
			if (!rep) out.append(id).append(":").append(cd).append(";");
			vars.SkillCooldownData = out.toString();
		}

		public static void tickAllCooldowns(SinsModVariables.PlayerVariables vars) {
			if (vars.SkillCooldownData == null || vars.SkillCooldownData.isEmpty()) return;

			String before = vars.SkillCooldownData;
			StringBuilder out = new StringBuilder();
			for (String e : before.split(";")) {
				if (e.isEmpty()) continue;
				String[] kv = e.split(":");
				if (kv.length != 2) continue;
				int cd = 0;
				try { cd = Integer.parseInt(kv[1]); } catch (Exception ignored) {}
				out.append(kv[0]).append(":").append(Math.max(0, cd - 1)).append(";");
			}

			String after = out.toString();
			if (!after.equals(before)) {
				vars.SkillCooldownData = after;
				vars.markSyncDirty();
			}
		}
	}
}