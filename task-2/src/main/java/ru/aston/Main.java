package ru.aston;


import java.util.Comparator;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		try {
			StudentJsonReader.readFromFile("task-2/Data/students.json")
					.stream()
					.peek(System.out::println)
					.map(Student::getBooks)
					.flatMap(List::stream)
					.sorted(Comparator.comparingInt(Book::getPages))
					.distinct()
					.filter(b -> b.getYear() > 2000)
					.limit(3)
					.map(Book::getYear)
					.findFirst()
					.ifPresentOrElse(
							System.out::println,
							() -> System.out.println("Unable to find any book released after 2000")
					);
		}
		catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}