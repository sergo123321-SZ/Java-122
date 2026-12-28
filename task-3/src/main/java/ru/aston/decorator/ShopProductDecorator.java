package ru.aston.decorator;

import org.jetbrains.annotations.NotNull;

public class ShopProductDecorator extends BaseProductDecorator {
	private static final double SURCHARGE_RATE = 2;
	public ShopProductDecorator(@NotNull Product decorated) {
		super(decorated);
	}

	@Override
	public double price() {
		return decorated.price() * SURCHARGE_RATE;
	}
	@Override
	public String name() {
		return "[From Shop] " +  decorated.name();
	}
}
