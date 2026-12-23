package ru.aston.decorator;

public class TaxProductDecorator extends BaseProductDecorator {

	private final double taxRate;

	public TaxProductDecorator(Product product, double taxRate) {
		super(product);
		if (taxRate <= 0) {
			throw new IllegalArgumentException("Invalid tax rate: " + taxRate);
		}
		this.taxRate = taxRate;
	}

	@Override
	public double price() {
		double p = decorated.price();
		return p + ((p * taxRate) / 100);
	}
}
