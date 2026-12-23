package ru.aston.decorator;

import org.jetbrains.annotations.NotNull;

public abstract class BaseProductDecorator implements Product {
	protected final Product decorated;

	protected BaseProductDecorator(@NotNull Product decorated) {
		this.decorated = decorated;
	}

	@Override
	public String name(){
		return decorated.name();
	}
}
