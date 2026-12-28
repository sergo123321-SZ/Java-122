package ru.aston.parallel;

public interface QueueManager {
	void awaitForMyTurn(int taskId) throws InterruptedException;
	void taskFinished(int taskId);
}
