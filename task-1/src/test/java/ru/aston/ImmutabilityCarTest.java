package ru.aston;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;


public class ImmutabilityCarTest {

	@Test
	@DisplayName("Check the immutability of the Car class")
	void whenChangeEngine_thenCarEngineNotChanged() {
		Engine engine = new Engine("I4", 98);
		Car car = new Car(engine, "Car 1");

		Engine carEngine = car.getEngine();

		assertThat(carEngine).isEqualTo(engine);
		assertThat(carEngine).isNotSameAs(engine);

		engine.setPower(888888.55);

		assertThat(carEngine).isNotEqualTo(engine);

		carEngine.setPower(99999.33);

		assertThat(carEngine).isNotEqualTo(engine);

		engine.setPower(99999.33);

		assertThat(carEngine).isEqualTo(engine);

		assertThat(car.getEngine()).isEqualTo(new Engine("I4", 98));
	}
}
