package de.technotrade;

import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.modules.entity.damage.Damage;
import com.hypixel.hytale.server.core.modules.entity.damage.DamageSystems;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;

public class BlockAwareDamageArmor extends DamageSystems.DamageArmor {

	/**
	 * Skips armor durability loss for blocked hits; otherwise defers to vanilla.
	 */
	@Override
	public void handle(int index, @Nonnull ArchetypeChunk<EntityStore> archetypeChunk, @Nonnull Store<EntityStore> store, @Nonnull CommandBuffer<EntityStore> commandBuffer, @Nonnull Damage damage) {
		final Boolean blocked = damage.getMetaStore().getIfPresentMetaObject(Damage.BLOCKED);
		if (blocked != null && blocked) return;

		super.handle(index, archetypeChunk, store, commandBuffer, damage);
	}
}
