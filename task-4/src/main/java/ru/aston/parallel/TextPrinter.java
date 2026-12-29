package ru.aston.parallel;

import org.jetbrains.annotations.NotNull;

public class TextPrinter implements Runnable {
	private final String text;

	public TextPrinter(@NotNull String text) {
		this.text = text;
	}

	@Override
	public void run() {
		System.out.println(text);

		try {
			Thread.sleep(5);
		}
		catch (InterruptedException ignored) {
			Thread.currentThread().interrupt();
		}
	}
}

