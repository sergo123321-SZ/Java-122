package ru.aston;


import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Main {
	public static void main(String[] args) {
		final int LOOKUP_YEAR = 2000;
		final int MAX_STREAM_SIZE = 3;
		try {
			URI uri = Objects.requireNonNull(Main.class.getResource("/students.json")).toURI();
			Path path = Paths.get(uri);
			StudentJsonReader.readFromFile(path.toAbsolutePath().toString())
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
		catch (IOException |
		       URISyntaxException e) {
			throw new RuntimeException(e);
		}
	}
}