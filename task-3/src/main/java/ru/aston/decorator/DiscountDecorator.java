package ru.aston.decorator;

public class DiscountDecorator extends BaseProductDecorator {
	private final double discount;
	public DiscountDecorator(Product product, double discount) {
		super(product);
		if (!Double.isFinite(discount) || discount <= 0 || discount > 100) {
			throw new IllegalArgumentException("Invalid discount: " + discount);
		}
		this.discount = discount;
	}

	@Override
	public double price() {
		double p = decorated.price();
		return p - ((p * discount) / 100);
	}
}
