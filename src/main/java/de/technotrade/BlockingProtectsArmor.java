package de.technotrade;

import com.hypixel.hytale.server.core.modules.entity.damage.DamageSystems;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;

public class BlockingProtectsArmor extends JavaPlugin {

	public BlockingProtectsArmor(@Nonnull JavaPluginInit init) {
		super(init);
	}

	@Override
	protected void setup() {
		if (EntityStore.REGISTRY.hasSystemClass(DamageSystems.DamageArmor.class)) {
			EntityStore.REGISTRY.unregisterSystem(DamageSystems.DamageArmor.class);
		} else {
			getLogger().atWarning().log("Vanilla DamageArmor system not found; registering BlockAwareDamageArmor anyway.");
		}

		getEntityStoreRegistry().registerSystem(new BlockAwareDamageArmor());
	}

	@Override
	protected void shutdown() {
		if (!EntityStore.REGISTRY.hasSystemClass(DamageSystems.DamageArmor.class)) {
			EntityStore.REGISTRY.registerSystem(new DamageSystems.DamageArmor());
		}
	}
}
