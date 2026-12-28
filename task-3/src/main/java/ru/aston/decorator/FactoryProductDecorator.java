package ru.aston.decorator;

import org.jetbrains.annotations.NotNull;

public class FactoryProductDecorator extends BaseProductDecorator {

	private static final double DISCOUNT_RATE = 0.75;
	public FactoryProductDecorator(@NotNull Product decorated) {
		super(decorated);
	}

	@Override
	public double price() {
		return decorated.price() * DISCOUNT_RATE;
	}
}
