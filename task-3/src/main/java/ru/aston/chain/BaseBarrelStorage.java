package ru.aston.chain;

import org.jetbrains.annotations.NotNull;
import ru.aston.builder.Barrel;

import java.util.Objects;

public abstract class BaseBarrelStorage implements BarrelStorage {
	protected BarrelStorage nextStorage;
	@Override
	public final BarrelStorage linkWith(@NotNull BarrelStorage storage) {
		nextStorage = Objects.requireNonNull(storage);

		return storage;
	}

	protected boolean handleNext(Barrel barrel) {
		return nextStorage != null && nextStorage.store(barrel);
	}
}
