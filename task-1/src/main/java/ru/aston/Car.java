package ru.aston;

import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public final class Car {
	private final Engine engine;
	private final String model;

	public Car(@NotNull Engine engine, @NotNull String model) {
		this.engine = new Engine(Objects.requireNonNull(engine, "The engine instance MUST be provided"));
		this.model = Objects.requireNonNull(model, "The model MUST be provided");
	}

	@Override
	public int hashCode() {
		return Objects.hash(engine, model);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Car otherCar)) {
			return false;
		}

		return engine.equals(otherCar.engine) && model.equals(otherCar.model);
	}

	@Override
	public String toString() {
		return "Car [engine=" + engine + ", model=" + model + "]";
	}

	public Engine getEngine() {
		return new Engine(engine);
	}

	public String getModel() {
		return model;
	}
}
