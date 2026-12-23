package ru.aston.proxy;

import org.jetbrains.annotations.NotNull;
import ru.aston.builder.Barrel;
import ru.aston.chain.BaseBarrelStorage;
import ru.aston.chain.LimitedStorage;

import java.util.LinkedList;
import java.util.List;

public class BarrelStorageProxy extends BaseBarrelStorage {
	private final List<LimitedStorage> storages = new LinkedList<>();
	BarrelStorageProxy() {
		storages.add(new LimitedStorage());
	}
	@Override
	public boolean store(@NotNull Barrel barrel) {
		if (storages.getLast().store(barrel)){
			return true;
		}
		LimitedStorage newStorage = new LimitedStorage();
		storages.add(newStorage);

		return newStorage.store(barrel);
	}
}
