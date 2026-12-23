package ru.aston.decorator;

import org.jetbrains.annotations.NotNull;

public class FactoryProductDecorator extends BaseProductDecorator {
	public FactoryProductDecorator(@NotNull Product decorated) {
		super(decorated);
	}

	@Override
	public double price() {
		return decorated.price() * 0.75;
	}
}
