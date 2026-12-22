package ru.aston.chain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.aston.builder.Barrel;

import java.util.ArrayList;
import java.util.List;

public class BarrelStorageTest {
	private final List<Barrel> barrels = new ArrayList<>();

	@BeforeEach
	public void setUp() {
		barrels.clear();
		barrels.add(Barrel.builder().setMaterial("Дуб").setStoring("Вода").setVolume(352.11).build());
		barrels.add(Barrel.builder().setMaterial("Полиэтилен").setStoring("Вино").setVolume(449.18).build());
		barrels.add(Barrel.builder().setMaterial("Пластик").setStoring("Вода").setVolume(43.29).build());
		barrels.add(Barrel.builder().setMaterial("Полиэтилен").setStoring("Вода").setVolume(354.96).build());
		barrels.add(Barrel.builder().setMaterial("Алюминий").setStoring("Вино").setVolume(300.98).build());
		barrels.add(Barrel.builder().setMaterial("Сталь").setStoring("Вино").setVolume(327.7).build());
		barrels.add(Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Вода").setVolume(115.54).build());
		barrels.add(Barrel.builder().setMaterial("Полиэтилен").setStoring("Нефть").setVolume(422.69).build());
		barrels.add(Barrel.builder().setMaterial("Полиэтилен").setStoring("Вода").setVolume(65.53).build());
		barrels.add(Barrel.builder().setMaterial("Сталь").setStoring("Масло").setVolume(466.24).build());
		barrels.add(Barrel.builder().setMaterial("Дуб").setStoring("Вода").setVolume(300.15).build());
		barrels.add(Barrel.builder().setMaterial("Полиэтилен").setStoring("Вино").setVolume(266.25).build());
		barrels.add(Barrel.builder().setMaterial("Алюминий").setStoring("Вода").setVolume(88.12).build());
		barrels.add(Barrel.builder().setMaterial("Сталь").setStoring("Нефть").setVolume(396.35).build());
		barrels.add(Barrel.builder().setMaterial("Дуб").setStoring("Бензин").setVolume(73.92).build());
		barrels.add(Barrel.builder().setMaterial("Сталь").setStoring("Пиво").setVolume(453.94).build());
		barrels.add(Barrel.builder().setMaterial("Алюминий").setStoring("Нефть").setVolume(255.22).build());
		barrels.add(Barrel.builder().setMaterial("Алюминий").setStoring("Бензин").setVolume(295.2).build());
		barrels.add(Barrel.builder().setMaterial("Дуб").setStoring("Пиво").setVolume(497.4).build());
		barrels.add(Barrel.builder().setMaterial("Сталь").setStoring("Бензин").setVolume(25.98).build());
		barrels.add(Barrel.builder().setMaterial("Сталь").setStoring("Масло").setVolume(239.22).build());
		barrels.add(Barrel.builder().setMaterial("Алюминий").setStoring("Вода").setVolume(7.34).build());
		barrels.add(Barrel.builder().setMaterial("Сталь").setStoring("Нефть").setVolume(155.69).build());
		barrels.add(Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Вода").setVolume(67.79).build());
		barrels.add(Barrel.builder().setMaterial("Сталь").setStoring("Бензин").setVolume(213.95).build());
	}

	@Test
	@DisplayName("Test low capacity storage")
	public void whenAddBarrelsInSmallStorage_thenOnlyFiveMustAdded() {
		LimitedStorage storage = new LimitedStorage();
		barrels.removeIf(storage::store);
		Assertions.assertEquals(20, barrels.size());
	}

	@Test
	@DisplayName("Test low safety storage")
	public void whenAddBarrelsInUnsafeStorage_thenOnlyExpectedMustAdded() {
		RestrictedStorage storage = new RestrictedStorage();
		List<Barrel> storedBarrels = new ArrayList<>();

		storeBarrels(barrels, storage, storedBarrels);

		List<Barrel> expectedBarrels = List.of(
				Barrel.builder().setMaterial("Алюминий").setStoring("Вино").setVolume(300.98).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Вино").setVolume(327.7).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Вода").setVolume(115.54).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Вода").setVolume(88.12).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Пиво").setVolume(453.94).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Вода").setVolume(7.34).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Вода").setVolume(67.79).build()
		);

		Assertions.assertEquals(expectedBarrels, storedBarrels);
	}

	static void storeBarrels(List<Barrel> barrels, BarrelStorage storage, List<Barrel> storedBarrels) {
		barrels.forEach(b -> {
			if (storage.store(b)) {
				storedBarrels.add(b);
			}
		});
	}

	@Test
	@DisplayName("Test small cells storage")
	public void whenAddBarrelsInSmallStorage_thenOnlyExpectedMustAdded() {
		SmallCellsStorage storage = new SmallCellsStorage();
		List<Barrel> storedBarrels = new ArrayList<>();
		storeBarrels(barrels, storage, storedBarrels);

		List<Barrel> expectedBarrels = List.of(
				Barrel.builder().setMaterial("Пластик").setStoring("Вода").setVolume(43.29).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Вода").setVolume(115.54).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Вода").setVolume(65.53).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Вино").setVolume(266.25).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Вода").setVolume(88.12).build(),
				Barrel.builder().setMaterial("Дуб").setStoring("Бензин").setVolume(73.92).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Нефть").setVolume(255.22).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Бензин").setVolume(295.2).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Бензин").setVolume(25.98).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Масло").setVolume(239.22).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Вода").setVolume(7.34).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Нефть").setVolume(155.69).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Вода").setVolume(67.79).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Бензин").setVolume(213.95).build()
		);

		Assertions.assertEquals(expectedBarrels, storedBarrels);
	}

	@Test
	@DisplayName("Test the chain")
	public void whenAddBarrelsInChain_thenOnlyExpectedMustAdded() {
		RestrictedStorage storage = new RestrictedStorage();
		SmallCellsStorage smallCellsStorage = new SmallCellsStorage();
		LimitedStorage limitedStorage = new LimitedStorage();
		storage.linkWith(smallCellsStorage).linkWith(limitedStorage);

		List<Barrel> storedBarrels = new ArrayList<>();

		storeBarrels(barrels, storage, storedBarrels);

		storedBarrels.forEach(System.out::println);

		List<Barrel> expectedBarrels = List.of(
				Barrel.builder().setMaterial("Дуб").setStoring("Вода").setVolume(352.11).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Вино").setVolume(449.18).build(),
				Barrel.builder().setMaterial("Пластик").setStoring("Вода").setVolume(43.29).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Вода").setVolume(354.96).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Вино").setVolume(300.98).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Вино").setVolume(327.7).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Вода").setVolume(115.54).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Нефть").setVolume(422.69).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Вода").setVolume(65.53).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Масло").setVolume(466.24).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Вино").setVolume(266.25).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Вода").setVolume(88.12).build(),
				Barrel.builder().setMaterial("Дуб").setStoring("Бензин").setVolume(73.92).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Пиво").setVolume(453.94).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Нефть").setVolume(255.22).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Бензин").setVolume(295.2).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Бензин").setVolume(25.98).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Масло").setVolume(239.22).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Вода").setVolume(7.34).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Нефть").setVolume(155.69).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Вода").setVolume(67.79).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Бензин").setVolume(213.95).build()
		);
		Assertions.assertEquals(expectedBarrels, storedBarrels);
	}
}
