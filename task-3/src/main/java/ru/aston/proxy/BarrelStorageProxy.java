package ru.aston.proxy;

import org.jetbrains.annotations.NotNull;
import ru.aston.builder.Barrel;
import ru.aston.chain.BaseBarrelStorage;
import ru.aston.chain.LimitedStorage;

import java.util.LinkedList;
import java.util.List;

public class BarrelStorageProxy extends BaseBarrelStorage {
	private final List<LimitedStorage> storages = new LinkedList<>();
	private LimitedStorage activStorage;
	public BarrelStorageProxy() {
		activStorage = new LimitedStorage();
		storages.add(activStorage);
	}
	@Override
	public boolean store(@NotNull Barrel barrel) {
		if (activStorage.store(barrel)){
			return true;
		}
		activStorage = new LimitedStorage();
		storages.add(activStorage);

		return activStorage.store(barrel);
	}
}
