package ru.aston.parallel;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

public class TextPrinterTest {
	@Test
	@DisplayName("Test parallel typing")
	public void whenBothStarted_thenOneTwoPrintExpected() {
		Runnable task1 = new TextPrinter("1");
		Runnable task2 = new TextPrinter("2");

		TasksManager tasksManager = new TasksManager();
		tasksManager.addTask(task1);
		tasksManager.addTask(task2);

		Thread terminator = new Thread(() -> {
			try {
				Thread.sleep(Duration.ofSeconds(2));
				tasksManager.stopTasks();
			}
			catch (InterruptedException ignored) {
			}
		});

		terminator.start();
		tasksManager.runTasks();
		tasksManager.waitForFinished();
	}
}
