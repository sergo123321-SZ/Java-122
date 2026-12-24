package ru.aston.chain;

import org.jetbrains.annotations.NotNull;
import ru.aston.builder.Barrel;

public interface BarrelStorage {
	boolean store(@NotNull Barrel barrel);

	BarrelStorage linkWith(@NotNull BarrelStorage storage);
}
