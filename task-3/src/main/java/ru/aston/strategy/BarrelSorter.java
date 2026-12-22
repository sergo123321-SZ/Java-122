package ru.aston.strategy;

import ru.aston.builder.Barrel;

import java.util.Comparator;
import java.util.List;

public class BarrelSorter {
	public static void sort(List<Barrel> barrels, SortType sortType) {
		sortType.doSort(barrels);
	}

	public enum SortType {
		BY_VOLUME {
			@Override
			void doSort(List<Barrel> barrels) {
				barrels.sort(Comparator.comparingDouble(Barrel::getVolume).thenComparing(Comparator.naturalOrder()));
			}
		},
		BY_STORING {
			@Override
			void doSort(List<Barrel> barrels) {
				barrels.sort(Comparator.comparing(Barrel::getStoring).thenComparing(Comparator.naturalOrder()));
			}
		},
		BY_MATERIAL {
			@Override
			void doSort(List<Barrel> barrels) {
				barrels.sort(Comparator.comparing(Barrel::getMaterial).thenComparing(Comparator.naturalOrder()));
			}
		};

		abstract void doSort(List<Barrel> barrels);
	}
}
