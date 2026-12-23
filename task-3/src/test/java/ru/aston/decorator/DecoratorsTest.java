package ru.aston.decorator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class DecoratorsTest {
	private final Product appleCake = new HomemadeProduct(500, "Apple Cake");


	@Test
	@DisplayName("Test unchangeable price")
	public void whenHomemadeProductCheckPrice_thenUnchangedExpected() {
		Assertions.assertEquals(500., appleCake.price());
	}
}
