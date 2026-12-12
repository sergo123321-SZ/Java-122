package ru.aston;

import java.util.Objects;

public final class Car {
	private final Engine engine;
	private final String model;

	public Car(Engine engine, String model) {
		this.engine = new Engine(engine);
		this.model = model;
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
	public int hashCode() {
		return Objects.hash(engine, model);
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
