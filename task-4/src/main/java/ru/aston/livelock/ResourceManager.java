package ru.aston.livelock;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ResourceManager {
	private final Lock lockA = new ReentrantLock();
	private final Lock lockB = new ReentrantLock();

	public boolean acquireResourceA(long time, @NotNull TimeUnit unit) throws InterruptedException {
		boolean retVal = lockA.tryLock(time, unit);
		if (retVal) {
			System.out.println("Resource A ACQUIRED");
		}
		return retVal;
	}

	public void releaseResourceA() {
		System.out.println("Resource A RELEASED");
		lockA.unlock();
	}

	public boolean acquireResourceB(long time, TimeUnit unit) throws InterruptedException {
		boolean retVal = lockB.tryLock(time, unit);
		if (retVal) {
			System.out.println("Resource B ACQUIRED");
		}
		return retVal;
	}

	public void releaseResourceB() {
		System.out.println("Resource B RELEASED");
		lockB.unlock();
	}
}
