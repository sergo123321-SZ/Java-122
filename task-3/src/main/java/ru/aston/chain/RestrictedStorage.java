package ru.aston.chain;

import org.jetbrains.annotations.NotNull;
import ru.aston.builder.Barrel;

import java.util.List;

public class RestrictedStorage extends BaseBarrelStorage {

	private static final List<String> ACCEPTABLE_MATERIALS = List.of("Сталь", "Нержавеющая сталь", "Алюминий");
	private static final List<String> ACCEPTABLE_STORES = List.of("Вода", "Пиво", "Вино");

	@Override
	public boolean store(@NotNull Barrel barrel) {
		return (ACCEPTABLE_STORES.contains(barrel.getStoring()) && ACCEPTABLE_MATERIALS.contains(barrel.getMaterial()))
				|| handleNext(barrel);
	}
}
