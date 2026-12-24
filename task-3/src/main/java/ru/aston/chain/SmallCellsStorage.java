package ru.aston.chain;

import org.jetbrains.annotations.NotNull;
import ru.aston.builder.Barrel;

public class SmallCellsStorage extends BaseBarrelStorage {
	private static final double MAX_VOLUME = 300.;
	@Override
	public boolean store(@NotNull Barrel barrel) {
		return barrel.getVolume() <= MAX_VOLUME || handleNext(barrel);
	}
}
