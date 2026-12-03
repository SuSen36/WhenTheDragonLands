package susen36.dragonlands.entitypatch.enderdragon;

import net.minecraft.world.entity.boss.enderdragon.phases.DragonDeathPhase;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;

public class PatchedPhases {
	public static final EnderDragonPhase<DragonFlyingPhase> FLYING = EnderDragonPhase.create(DragonFlyingPhase.class, "Flying");
	public static final EnderDragonPhase<DragonChargePhase> CHARGE = EnderDragonPhase.create(DragonChargePhase.class, "Charge");
	public static final EnderDragonPhase<DragonGroundBattlePhase> GROUND_BATTLE = EnderDragonPhase.create(DragonGroundBattlePhase.class, "Ground Battle");
	public static final EnderDragonPhase<DragonGroundIdlePhase> GROUND_IDLE = EnderDragonPhase.create(DragonGroundIdlePhase.class, "Ground Idle");
	public static final EnderDragonPhase<DragonLandingPhase> LANDING = EnderDragonPhase.create(DragonLandingPhase.class, "Landing");
	public static final EnderDragonPhase<DragonAirstrikePhase> AIRSTRIKE = EnderDragonPhase.create(DragonAirstrikePhase.class, "Airstrike");
	// Reuse the vanilla phase identity for saves, synchronization and death checks.
	public static final EnderDragonPhase<DragonDeathPhase> DYING = EnderDragonPhase.DYING;
	// Keep the retired shield slot so later phase IDs do not shift in existing saves.
	static final EnderDragonPhase<DragonGroundBattlePhase> LEGACY_CRYSTAL_LINK = EnderDragonPhase.create(DragonGroundBattlePhase.class, "Legacy Crystal Link");
	public static final int LEGACY_TOUCHDOWN_ID = LEGACY_CRYSTAL_LINK.getId() + 1;
}