package ru.aston;


import java.io.IOException;
import java.util.Comparator;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		final int LOOKUP_YEAR = 2000;
		final int MAX_STREAM_SIZE = 3;
		try {
			StudentJsonReader.readFromFile("task-2/Data/students.json")
					.stream()
					.peek(System.out::println)
					.map(Student::getBooks)
					.flatMap(List::stream)
					.sorted(Comparator.comparingInt(Book::getPages))
					.distinct()
					.filter(b -> b.getYear() > LOOKUP_YEAR)
					.limit(MAX_STREAM_SIZE)
					.map(Book::getYear)
					.findFirst()
					.ifPresentOrElse(System.out::println, () -> System.out.println("Unable to find any book released after 2000"));
		}
		catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
}