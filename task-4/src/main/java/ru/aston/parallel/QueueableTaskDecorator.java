package ru.aston.parallel;

import org.jetbrains.annotations.NotNull;

public class QueueableTaskDecorator implements Runnable {
	private final Runnable decorated;
	private final QueueManager manager;
	private final int taskId;

	public QueueableTaskDecorator(@NotNull Runnable decorated, @NotNull QueueManager manager, int taskId) {
		this.decorated = decorated;
		this.manager = manager;
		this.taskId = taskId;
	}

	@Override
	public void run() {
		while (!Thread.currentThread().isInterrupted()) {
			try {
				manager.awaitForMyTurn(taskId);
			}
			catch (InterruptedException e) {
				return;
			}
			decorated.run();
			manager.taskFinished(taskId);
		}
	}
}
