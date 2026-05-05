package net.mcreator.sins.party;

import java.util.HashSet;
import java.util.Set;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.Team;

public class PartyUtils {
	private PartyUtils() {
	}

	public static final String PARTY_PREFIX = "party_";
	public static final int MAX_PARTY_SIZE = 5;

	private static final String NBT_INVITE_PARTY = "sins_party_invite";
	private static final String NBT_INVITE_LEADER_UUID = "sins_party_invite_leader_uuid";
	private static final String NBT_INVITE_LEADER_NAME = "sins_party_invite_leader_name";

	private static final String NBT_PARTY_LEADER_UUID = "sins_party_leader_uuid";
	private static final String NBT_PARTY_LEADER_NAME = "sins_party_leader_name";

	public static String getScoreboardEntry(Entity entity) {
		if (entity instanceof ServerPlayer sp) {
			return sp.getGameProfile().getName();
		}
		return entity.getStringUUID();
	}

	public static PlayerTeam getTeam(Entity entity) {
		if (entity == null || entity.level().isClientSide())
			return null;
		return entity.level().getScoreboard().getPlayersTeam(getScoreboardEntry(entity));
	}

	public static String getPartyName(Entity entity) {
		PlayerTeam team = getTeam(entity);
		if (team == null)
			return "";
		String name = team.getName();
		return name.startsWith(PARTY_PREFIX) ? name : "";
	}

	public static boolean isInParty(Entity entity) {
		return !getPartyName(entity).isEmpty();
	}

	public static boolean isSameParty(Entity a, Entity b) {
		if (a == null || b == null)
			return false;
		String pa = getPartyName(a);
		String pb = getPartyName(b);
		return !pa.isEmpty() && pa.equals(pb);
	}

	public static int getPartySize(ServerPlayer player) {
		if (player == null)
			return 0;

		String partyName = getPartyName(player);
		if (partyName.isEmpty())
			return 0;

		PlayerTeam team = player.serverLevel().getScoreboard().getPlayerTeam(partyName);
		if (team == null)
			return 0;

		return team.getPlayers().size();
	}

	public static String createPartyName(ServerPlayer leader) {
		return PARTY_PREFIX + leader.getUUID().toString().replace("-", "").substring(0, 12);
	}

	public static void send(Entity entity, String text) {
		if (entity instanceof ServerPlayer sp) {
			sp.sendSystemMessage(Component.literal(text));
		}
	}

	public static void setLeaderData(ServerPlayer player, ServerPlayer leader) {
		if (player == null || leader == null)
			return;
		player.getPersistentData().putString(NBT_PARTY_LEADER_UUID, leader.getUUID().toString());
		player.getPersistentData().putString(NBT_PARTY_LEADER_NAME, leader.getGameProfile().getName());
	}

	public static void clearLeaderData(ServerPlayer player) {
		if (player == null)
			return;
		player.getPersistentData().putString(NBT_PARTY_LEADER_UUID, "");
		player.getPersistentData().putString(NBT_PARTY_LEADER_NAME, "");
	}

	public static String getLeaderUUID(ServerPlayer player) {
		if (player == null)
			return "";
		return player.getPersistentData().getString(NBT_PARTY_LEADER_UUID);
	}

	public static String getLeaderName(ServerPlayer player) {
		if (player == null)
			return "";
		return player.getPersistentData().getString(NBT_PARTY_LEADER_NAME);
	}

	public static boolean isLeader(ServerPlayer player) {
		if (player == null)
			return false;
		String leaderUuid = getLeaderUUID(player);
		return !leaderUuid.isEmpty() && leaderUuid.equals(player.getUUID().toString());
	}

	public static void setInviteData(ServerPlayer target, String partyName, ServerPlayer leader) {
		if (target == null || leader == null)
			return;
		target.getPersistentData().putString(NBT_INVITE_PARTY, partyName);
		target.getPersistentData().putString(NBT_INVITE_LEADER_UUID, leader.getUUID().toString());
		target.getPersistentData().putString(NBT_INVITE_LEADER_NAME, leader.getGameProfile().getName());
	}

	public static void clearInviteData(ServerPlayer player) {
		if (player == null)
			return;
		player.getPersistentData().putString(NBT_INVITE_PARTY, "");
		player.getPersistentData().putString(NBT_INVITE_LEADER_UUID, "");
		player.getPersistentData().putString(NBT_INVITE_LEADER_NAME, "");
	}

	public static boolean hasInvite(ServerPlayer player) {
		if (player == null)
			return false;
		return !player.getPersistentData().getString(NBT_INVITE_PARTY).isEmpty();
	}

	public static String getInvitedPartyName(ServerPlayer player) {
		if (player == null)
			return "";
		return player.getPersistentData().getString(NBT_INVITE_PARTY);
	}

	public static String getInvitedLeaderUUID(ServerPlayer player) {
		if (player == null)
			return "";
		return player.getPersistentData().getString(NBT_INVITE_LEADER_UUID);
	}

	public static String getInvitedLeaderName(ServerPlayer player) {
		if (player == null)
			return "";
		return player.getPersistentData().getString(NBT_INVITE_LEADER_NAME);
	}

	public static PlayerTeam createParty(ServerPlayer leader) {
		if (leader == null)
			return null;

		if (isInParty(leader)) {
			if (isLeader(leader)) {
				send(leader, "You are already leading a party.");
				return getTeam(leader);
			} else {
				send(leader, "Leave your current party first.");
				return null;
			}
		}

		Scoreboard scoreboard = leader.serverLevel().getScoreboard();
		String partyName = createPartyName(leader);

		PlayerTeam team = scoreboard.getPlayerTeam(partyName);
		if (team == null) {
			team = scoreboard.addPlayerTeam(partyName);
		}

		team.setAllowFriendlyFire(false);
		team.setSeeFriendlyInvisibles(true);
		team.setNameTagVisibility(Team.Visibility.ALWAYS);
		team.setDeathMessageVisibility(Team.Visibility.ALWAYS);

		scoreboard.addPlayerToTeam(leader.getGameProfile().getName(), team);
		setLeaderData(leader, leader);

		send(leader, "Party created.");
		return team;
	}

	public static boolean invite(ServerPlayer leader, ServerPlayer target) {
		if (leader == null || target == null)
			return false;

		if (leader == target) {
			send(leader, "You cannot invite yourself.");
			return false;
		}

		if (!isInParty(leader)) {
			if (createParty(leader) == null)
				return false;
		}

		if (!isLeader(leader)) {
			send(leader, "Only the party leader can invite players.");
			return false;
		}

		if (isInParty(target)) {
			send(leader, target.getGameProfile().getName() + " is already in a party.");
			return false;
		}

		String partyName = getPartyName(leader);
		if (partyName.isEmpty())
			return false;

		PlayerTeam team = leader.serverLevel().getScoreboard().getPlayerTeam(partyName);
		if (team == null)
			return false;

		if (team.getPlayers().size() >= MAX_PARTY_SIZE) {
			send(leader, "Your party is full.");
			return false;
		}

		setInviteData(target, partyName, leader);

		send(leader, "Invitation sent to " + target.getGameProfile().getName() + ".");
		send(target, leader.getGameProfile().getName() + " invited you to a party.");
		send(target, "Use /sinsparty accept or /sinsparty decline.");
		return true;
	}

	public static boolean acceptInvite(ServerPlayer player) {
		if (player == null)
			return false;

		if (!hasInvite(player)) {
			send(player, "You have no pending party invitation.");
			return false;
		}

		if (isInParty(player)) {
			send(player, "Leave your current party first.");
			return false;
		}

		String partyName = getInvitedPartyName(player);
		String leaderUUID = getInvitedLeaderUUID(player);
		String leaderName = getInvitedLeaderName(player);

		Scoreboard scoreboard = player.serverLevel().getScoreboard();
		PlayerTeam team = scoreboard.getPlayerTeam(partyName);

		if (team == null || !partyName.startsWith(PARTY_PREFIX)) {
			clearInviteData(player);
			send(player, "That party no longer exists.");
			return false;
		}

		if (team.getPlayers().size() >= MAX_PARTY_SIZE) {
			clearInviteData(player);
			send(player, "That party is full.");
			return false;
		}

		scoreboard.addPlayerToTeam(player.getGameProfile().getName(), team);
		player.getPersistentData().putString(NBT_PARTY_LEADER_UUID, leaderUUID);
		player.getPersistentData().putString(NBT_PARTY_LEADER_NAME, leaderName);

		clearInviteData(player);

		send(player, "You joined the party.");
		broadcastToParty(player.serverLevel(), partyName, player.getGameProfile().getName() + " joined the party.");
		return true;
	}

	public static boolean declineInvite(ServerPlayer player) {
		if (player == null)
			return false;

		if (!hasInvite(player)) {
			send(player, "You have no pending party invitation.");
			return false;
		}

		String leaderName = getInvitedLeaderName(player);
		clearInviteData(player);

		send(player, "Party invitation declined.");

		if (!leaderName.isEmpty()) {
			ServerPlayer leader = player.server.getPlayerList().getPlayerByName(leaderName);
			if (leader != null) {
				send(leader, player.getGameProfile().getName() + " declined your invitation.");
			}
		}
		return true;
	}

	public static boolean leaveParty(ServerPlayer player) {
		if (player == null)
			return false;

		String partyName = getPartyName(player);
		if (partyName.isEmpty()) {
			send(player, "You are not in a party.");
			return false;
		}

		if (isLeader(player)) {
			send(player, "You are the party leader. Use /sinsparty disband.");
			return false;
		}

		Scoreboard scoreboard = player.serverLevel().getScoreboard();
		PlayerTeam team = scoreboard.getPlayerTeam(partyName);
		if (team == null) {
			clearLeaderData(player);
			return false;
		}

		scoreboard.removePlayerFromTeam(player.getGameProfile().getName(), team);
		clearLeaderData(player);

		send(player, "You left the party.");
		broadcastToParty(player.serverLevel(), partyName, player.getGameProfile().getName() + " left the party.");

		cleanupEmptyParty(player.serverLevel(), partyName);
		return true;
	}

	public static boolean disbandParty(ServerPlayer leader) {
		if (leader == null)
			return false;

		String partyName = getPartyName(leader);
		if (partyName.isEmpty()) {
			send(leader, "You are not in a party.");
			return false;
		}

		if (!isLeader(leader)) {
			send(leader, "Only the party leader can disband the party.");
			return false;
		}

		Scoreboard scoreboard = leader.serverLevel().getScoreboard();
		PlayerTeam team = scoreboard.getPlayerTeam(partyName);
		if (team == null) {
			clearLeaderData(leader);
			return false;
		}

		Set<String> members = new HashSet<>(team.getPlayers());
		for (String memberName : members) {
			scoreboard.removePlayerFromTeam(memberName, team);
			ServerPlayer member = leader.server.getPlayerList().getPlayerByName(memberName);
			if (member != null) {
				clearLeaderData(member);
				send(member, "The party was disbanded.");
			}
		}

		scoreboard.removePlayerTeam(team);
		return true;
	}

	public static boolean kick(ServerPlayer leader, ServerPlayer target) {
		if (leader == null || target == null)
			return false;

		String partyName = getPartyName(leader);
		if (partyName.isEmpty()) {
			send(leader, "You are not in a party.");
			return false;
		}

		if (!isLeader(leader)) {
			send(leader, "Only the party leader can kick members.");
			return false;
		}

		if (leader == target) {
			send(leader, "You cannot kick yourself.");
			return false;
		}

		if (!isSameParty(leader, target)) {
			send(leader, target.getGameProfile().getName() + " is not in your party.");
			return false;
		}

		Scoreboard scoreboard = leader.serverLevel().getScoreboard();
		PlayerTeam team = scoreboard.getPlayerTeam(partyName);
		if (team == null)
			return false;

		scoreboard.removePlayerFromTeam(target.getGameProfile().getName(), team);
		clearLeaderData(target);

		send(target, "You were kicked from the party.");
		send(leader, target.getGameProfile().getName() + " was kicked from the party.");
		broadcastToParty(leader.serverLevel(), partyName, target.getGameProfile().getName() + " was kicked from the party.");

		cleanupEmptyParty(leader.serverLevel(), partyName);
		return true;
	}

	public static void cleanupEmptyParty(ServerLevel level, String partyName) {
		if (level == null || partyName == null || partyName.isEmpty())
			return;

		Scoreboard scoreboard = level.getScoreboard();
		PlayerTeam team = scoreboard.getPlayerTeam(partyName);
		if (team != null && team.getPlayers().isEmpty()) {
			scoreboard.removePlayerTeam(team);
		}
	}

	public static void broadcastToParty(ServerLevel level, String partyName, String message) {
		if (level == null || partyName == null || partyName.isEmpty())
			return;

		PlayerTeam team = level.getScoreboard().getPlayerTeam(partyName);
		if (team == null)
			return;

		for (String memberName : team.getPlayers()) {
			ServerPlayer sp = level.getServer().getPlayerList().getPlayerByName(memberName);
			if (sp != null) {
				send(sp, message);
			}
		}
	}
}