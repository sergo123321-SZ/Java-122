package ru.aston.strategy;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.aston.builder.Barrel;

import java.util.ArrayList;
import java.util.List;

public class BarrelSorterTest {
	private List<Barrel> barrels;

	@BeforeEach
	void setUp() {
		barrels = new ArrayList<>();
		barrels.add(Barrel.builder().setMaterial("Сталь").setStoring("Нефть").setVolume(386.41).build());
		barrels.add(Barrel.builder().setMaterial("Полиэтилен").setStoring("Вино").setVolume(354.13).build());
		barrels.add(Barrel.builder().setMaterial("Алюминий").setStoring("Пиво").setVolume(133.95).build());
		barrels.add(Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Пиво").setVolume(291.48).build());
		barrels.add(Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Масло").setVolume(438.0).build());
		barrels.add(Barrel.builder().setMaterial("Полиэтилен").setStoring("Масло").setVolume(206.22).build());
		barrels.add(Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Масло").setVolume(98.89).build());
		barrels.add(Barrel.builder().setMaterial("Дуб").setStoring("Вино").setVolume(192.54).build());
		barrels.add(Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Вино").setVolume(278.87).build());
		barrels.add(Barrel.builder().setMaterial("Сталь").setStoring("Масло").setVolume(434.89).build());
	}

	@Test
	@DisplayName("Sort by volume test")
	public void whenByVolumeSort_thenByVolumeSortedExpected() {
		List<Barrel> expected = List.of(
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Масло").setVolume(98.89).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Пиво").setVolume(133.95).build(),
				Barrel.builder().setMaterial("Дуб").setStoring("Вино").setVolume(192.54).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Масло").setVolume(206.22).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Вино").setVolume(278.87).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Пиво").setVolume(291.48).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Вино").setVolume(354.13).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Нефть").setVolume(386.41).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Масло").setVolume(434.89).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Масло").setVolume(438.0).build()
		);

		BarrelSorter.sort(barrels, BarrelSorter.SortType.BY_VOLUME);

		Assertions.assertEquals(expected, barrels);
	}

	@Test
	@DisplayName("Sort by material test")
	public void whenByMaterialSort_thenByMaterialSortedExpected() {
		List<Barrel> expected = List.of(
				Barrel.builder().setMaterial("Алюминий").setStoring("Пиво").setVolume(133.95).build(),
				Barrel.builder().setMaterial("Дуб").setStoring("Вино").setVolume(192.54).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Масло").setVolume(98.89).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Вино").setVolume(278.87).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Пиво").setVolume(291.48).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Масло").setVolume(438.0).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Масло").setVolume(206.22).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Вино").setVolume(354.13).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Нефть").setVolume(386.41).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Масло").setVolume(434.89).build()
		);

		BarrelSorter.sort(barrels, BarrelSorter.SortType.BY_MATERIAL);

		Assertions.assertEquals(expected, barrels);
	}

	@Test
	@DisplayName("Sort by storing test")
	public void whenByStoringSort_thenByStoringSortedExpected() {
		List<Barrel> expected = List.of(
				Barrel.builder().setMaterial("Дуб").setStoring("Вино").setVolume(192.54).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Вино").setVolume(278.87).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Вино").setVolume(354.13).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Масло").setVolume(98.89).build(),
				Barrel.builder().setMaterial("Полиэтилен").setStoring("Масло").setVolume(206.22).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Масло").setVolume(434.89).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Масло").setVolume(438.0).build(),
				Barrel.builder().setMaterial("Сталь").setStoring("Нефть").setVolume(386.41).build(),
				Barrel.builder().setMaterial("Алюминий").setStoring("Пиво").setVolume(133.95).build(),
				Barrel.builder().setMaterial("Нержавеющая сталь").setStoring("Пиво").setVolume(291.48).build()
		);

		BarrelSorter.sort(barrels, BarrelSorter.SortType.BY_STORING);

		Assertions.assertEquals(expected, barrels);
	}
}
