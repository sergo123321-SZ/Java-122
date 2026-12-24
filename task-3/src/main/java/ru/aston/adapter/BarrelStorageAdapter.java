package ru.aston.adapter;

import org.jetbrains.annotations.NotNull;
import ru.aston.builder.Barrel;
import ru.aston.chain.BaseBarrelStorage;

public class BarrelStorageAdapter extends BaseBarrelStorage {
	private final LegacyBarrelStorage adaptee;

	public BarrelStorageAdapter(@NotNull LegacyBarrelStorage adaptee) {
		this.adaptee = adaptee;
	}

	@Override
	public boolean store(@NotNull Barrel barrel) {
		return adaptee.addBarrel(barrel);
	}
}
