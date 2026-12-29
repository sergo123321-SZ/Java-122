package ru.aston.livelock;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.concurrent.TimeUnit;

public class LivelockTest {
	private static final long LOCK_TIME = 500;
	private static final TimeUnit LOCK_UNIT = TimeUnit.MILLISECONDS;

	@Test
	@Timeout(value = 3, unit = TimeUnit.SECONDS)
	@DisplayName("Livelock test")
	void whenIncorrectResourceAcquired_thenLivelockExpected() {
		ResourceManager rm = new ResourceManager();
		Thread t1 = new Thread(() -> {
			try {
				boolean ok = false;
				while (!ok) {
					boolean isAAcquired = rm.acquireResourceA(LOCK_TIME, LOCK_UNIT);
					boolean isBAcquired = rm.acquireResourceB(LOCK_TIME, LOCK_UNIT);
					ok = isAAcquired && isBAcquired;
					if (!ok && isAAcquired) {
						rm.releaseResourceA();
					}
					if (!ok && isBAcquired) {
						rm.releaseResourceB();
					}
				}
				rm.releaseResourceA();
				rm.releaseResourceB();
				Assertions.assertFalse(true, "Livelock break");
			}
			catch (InterruptedException ignored) {
			}
		});
		Thread t2 = new Thread(() -> {
			try {
				boolean ok = false;
				while (!ok) {
					boolean isBAcquired = rm.acquireResourceB(LOCK_TIME, LOCK_UNIT);
					boolean isAAcquired = rm.acquireResourceA(LOCK_TIME, LOCK_UNIT);
					ok = isAAcquired && isBAcquired;
					if (!ok && isAAcquired) {
						rm.releaseResourceA();
					}
					if (!ok && isBAcquired) {
						rm.releaseResourceB();
					}
				}
				rm.releaseResourceA();
				rm.releaseResourceB();
				Assertions.assertFalse(true, "Livelock break");
			}
			catch (InterruptedException ignored) {
			}
		});

		t1.start();
		t2.start();
		try {
			t1.join();
			t2.join();
		}
		catch (InterruptedException ignored) {
		}

		Assertions.assertTrue(false, "Livelock expected");
	}
}
