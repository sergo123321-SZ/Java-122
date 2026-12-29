package ru.aston.deadlock;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.concurrent.TimeUnit;

public class DeadlockTest {
	@Test
	@Timeout(value = 3, unit = TimeUnit.SECONDS)
	@DisplayName("Deadlock test")
	void whenIncorrectDataAccessLogicUsed_thenDeadlockExpected() {
		DataAccessor dataAccessor = new DataAccessor();
		dataAccessor.beginTransaction();
		int data = 0;
		Thread t = new Thread(dataAccessor::getData);
		t.start();
		try {
			t.join();
		}
		catch (InterruptedException e) {}
		dataAccessor.write(data);
		dataAccessor.commitTransaction();
	}
}
