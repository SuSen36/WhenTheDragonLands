package susen36.dragonlands.entitypatch.enderdragon;

import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.DragonPhaseInstance;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhaseManager;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import susen36.dragonlands.EpicDragonFight;
import susen36.dragonlands.entitypatch.IDragonPatch;

import java.util.Arrays;

@Mod.EventBusSubscriber(modid = EpicDragonFight.MODID)
public class PhaseManagerPatch extends EnderDragonPhaseManager {
	private DragonPhaseInstance[] patchedPhases = new DragonPhaseInstance[EnderDragonPhase.getCount()];
	
	public PhaseManagerPatch(EnderDragon dragon) {
		super(dragon);
	}
	
	public static void install(EnderDragon dragon) {
		DragonPhaseInstance current = dragon.phaseManager.getCurrentPhase();
		EnderDragonPhase<?> start = EnderDragonPhase.getById(dragon.getEntityData().get(EnderDragon.DATA_PHASE));
		if (current != null && accepts(current.getPhase())) {
			start = current.getPhase();
		}
		dragon.phaseManager = new PhaseManagerPatch(dragon);
		dragon.phaseManager.setPhase(accepts(start) ? start : PatchedPhases.FLYING);
	}

	// A later constructor callback may have replaced the field. Repair only at lifecycle boundaries.
	public static void ensureInstalled(EnderDragon dragon) {
		if (dragon.phaseManager.getClass() != PhaseManagerPatch.class) {
			install(dragon);
		}
	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void onJoinLevel(EntityJoinLevelEvent event) {
		if (event.getEntity() instanceof EnderDragon dragon) {
			ensureInstalled(dragon);
		}
	}

	private static boolean accepts(EnderDragonPhase<?> phase) {
		return phase == PatchedPhases.DYING || PatchedDragonPhase.class.isAssignableFrom(phase.instanceClass);
	}

	@SuppressWarnings("unchecked")
	@Override
	public <T extends DragonPhaseInstance> T getPhase(EnderDragonPhase<T> phase) {
		if (this.patchedPhases != null) {
			int i = phase.getId();
			if (i >= this.patchedPhases.length) {
				this.patchedPhases = Arrays.copyOf(this.patchedPhases, EnderDragonPhase.getCount());
			}
			
			if (this.patchedPhases[i] == null) {
				this.patchedPhases[i] = phase.createInstance(this.dragon);
			}
			
			return (T)this.patchedPhases[i];
		} else {
			return (T)phase.createInstance(this.dragon);
		}
	}
	
	@Override
	public void setPhase(EnderDragonPhase<?> phase) {
		DragonPhaseInstance previous = this.getCurrentPhase();
		if (phase == PatchedPhases.LEGACY_CRYSTAL_LINK) {
			super.setPhase(PatchedPhases.GROUND_BATTLE);
		} else if (accepts(phase)) {
			super.setPhase(phase);
		}
		if (this.getCurrentPhase() != previous && this.dragon.getPhaseManager() == this) {
			IDragonPatch patch = (IDragonPatch)this.dragon;
			patch.setFlyingPhase(patch.isFlyingPhase());
		}
	}
}