package ru.aston.chain;

import org.jetbrains.annotations.NotNull;
import ru.aston.builder.Barrel;

public class LimitedStorage extends BaseBarrelStorage{
	private int size = 5;
	@Override
	public boolean store(@NotNull Barrel barrel) {
		return (size-- > 0) || handleNext(barrel);
	}
}
