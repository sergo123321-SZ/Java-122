package ru.aston;

import java.util.Objects;

public class Engine {
	private String name;
	private double power;


	public Engine(Engine other) {
		this.name = other.name;
		this.power = other.power;
	}

	public Engine(String name, double power) {
		this.name = name;
		this.power = power;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}

		if (!(obj instanceof Engine otherEngine)) {
			return false;
		}

		return this.name.equals(otherEngine.name) && this.power == otherEngine.power;
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, power);
	}

	@Override
	public String toString() {
		return "Engine [name=" + name + ", power=" + power + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPower() {
		return power;
	}

	public void setPower(double power) {
		this.power = power;
	}
}
