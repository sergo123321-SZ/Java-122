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

	@Test
	@DisplayName("Test discount decorator")
	public void whenDiscountDecoratorCheckPrice_thenLowerPriceExpected() {
		Product withDiscount = new DiscountDecorator(appleCake, 10);
		Assertions.assertEquals(450., withDiscount.price());
	}

	@Test
	@DisplayName("Test factory product")
	public void whenFactoryProductCheckPrice_thenLowerPriceExpected() {
		Product factoryProduct = new FactoryProductDecorator(appleCake);
		Assertions.assertEquals(375., factoryProduct.price());
	}

	@Test
	@DisplayName("Test shop product")
	public void whenShopProductCheckPrice_thenHigherPriceExpected() {
		Product shopProduct = new ShopProductDecorator(appleCake);
		Assertions.assertEquals(1000., shopProduct.price());
	}

	@Test
	@DisplayName("Test tax product")
	public void whenTaxProductCheckPrice_thenHigherPriceExpected() {
		Product taxProduct = new TaxProductDecorator(appleCake, 20);
		Assertions.assertEquals(600., taxProduct.price());
	}

	@Test
	@DisplayName("Test shop with tax product")
	public void whenShopTaxProductCheckPrice_thenHigherPriceExpected() {
		Product product = new TaxProductDecorator(new ShopProductDecorator(appleCake), 13);
		Assertions.assertEquals(1130., product.price());
	}

	@Test
	@DisplayName("Test shop product with tax and discount")
	public void whenShopProductWithTaxDiscountCheckPrice_thenHigherPriceExpected() {
		Product product = new TaxProductDecorator(new ShopProductDecorator(appleCake), 13);
		Product withDiscount = new DiscountDecorator(product, 10);
		Assertions.assertEquals(1017., withDiscount.price());
	}
}
