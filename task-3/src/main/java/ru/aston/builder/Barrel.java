package ru.aston.builder;

import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.Objects;

public class Barrel implements Comparable<Barrel> {
	private static final Comparator<Barrel> COMPARATOR = Comparator.comparingDouble(Barrel::getVolume)
			.thenComparing(Barrel::getStoring)
			.thenComparing(Barrel::getMaterial);

	private final double volume;
	private final String storing;
	private final String material;

	private Barrel(double volume, @NotNull String storing, @NotNull String material) {
		if (!Double.isFinite(volume) || volume <= 0) {
			throw new IllegalArgumentException("volume MUST be > 0 and finite");
		}
		this.volume = volume;
		this.storing = Objects.requireNonNull(storing, "storing MUST be provided");
		this.material = Objects.requireNonNull(material, "material MUST be provided");
	}

	static public Builder builder() {
		return new Builder();
	}

	@Override
	public int hashCode() {
		return Objects.hash(volume, storing, material);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Barrel other)) {
			return false;
		}

		return Double.compare(volume, other.volume) == 0 && Objects.equals(storing, other.storing) && Objects.equals(
				material,
				other.material
		);
	}

	@Override
	public String toString() {
		return "Barrel [volume=" + volume + ", storing=" + storing + ", material=" + material + "]";
	}

	@Override
	public int compareTo(@NotNull Barrel other) {
		return COMPARATOR.compare(this, other);
	}

	public double getVolume() {
		return volume;
	}

	public String getStoring() {
		return storing;
	}

	public String getMaterial() {
		return material;
	}

	public static class Builder {
		private double volume;
		private String storing;
		private String material;

		public Barrel build() {
			return new Barrel(volume, storing, material);
		}

		public Builder setVolume(double volume) {
			this.volume = volume;
			return this;
		}

		public Builder setStoring(@NotNull String storing) {
			this.storing = storing;
			return this;
		}

		public Builder setMaterial(@NotNull String material) {
			this.material = material;
			return this;
		}
	}
}
