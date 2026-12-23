package ru.aston.decorator;

import org.jetbrains.annotations.NotNull;

public class ShopProductDecorator extends BaseProductDecorator {
	public ShopProductDecorator(@NotNull Product decorated) {
		super(decorated);
	}

	@Override
	public double price() {
		return decorated.price() * 2;
	}
	@Override
	public String name() {
		return "[From Shop] " +  decorated.name();
	}
}
