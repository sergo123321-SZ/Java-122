package ru.aston.deadlock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DataAccessor {
	private final Lock lock = new ReentrantLock();
	private int data = 0;

	public void beginTransaction() {
		lock.lock();
	}

	public void write(int data) {
		this.data = data;
	}

	public void commitTransaction() {
		lock.unlock();
	}

	public int getData() {
		try {
			lock.lock();
			return data;
		}
		finally {
			lock.unlock();
		}
	}
}
