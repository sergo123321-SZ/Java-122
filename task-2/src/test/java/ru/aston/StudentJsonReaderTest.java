package ru.aston;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;

public class StudentJsonReaderTest {
	String getDataFilePath() {
		URI uri;
		try {
			uri = Objects.requireNonNull(Main.class.getResource("/students.json")).toURI();
		}
		catch (URISyntaxException e) {
			throw new RuntimeException(e);
		}

		return Paths.get(uri).toString();
	}

	@Test
	@DisplayName("Test Reading from JSON")
	void whenReadingFromValidJsonFile_thenStudentsAreParsedCorrectly() {
		List<Student> students;
		try {
			students = StudentJsonReader.readFromFile(getDataFilePath());
		}
		catch (Exception e) {
			throw new RuntimeException(e);
		}
		Assertions.assertNotNull(students);
		Assertions.assertFalse(students.isEmpty());
		Assertions.assertEquals(15, students.size());

		Assertions.assertEquals(
				students.getFirst(), new Student(
						"fe5b5a6c-9411-47bb-be31-15fbbd93ec7a", "Александр Смирнов", List.of(
						new Book("Граф Монте-Кристо", "Александр Дюма", 1248, 1844),
						new Book("Остров сокровищ", "Роберт Льюис Стивенсон", 320, 1883),
						new Book("Шерлок Холмс", "Артур Конан Дойл", 416, 1892),
						new Book("Двадцать тысяч лье под водой", "Жюль Верн", 544, 1870),
						new Book("Дети капитана Гранта", "Жюль Верн", 832, 1868),
						new Book("Капитанская дочка", "Александр Пушкин", 192, 1836)
				)
				)
		);

		Assertions.assertEquals(new Book("Титан", "Теодор Драйзер", 704, 1914), students.get(10).getBooks().get(3));
	}

	@Test
	@DisplayName("Test reading from wrong path")
	void whenReadingFromNonExistentFile_thenIOExceptionIsThrown() {
		IOException e = Assertions.assertThrowsExactly(IOException.class, () -> StudentJsonReader.readFromFile("/from/invalid/path.json"));

		Assertions.assertEquals("Unable to read file '/from/invalid/path.json' ensure the file exists and is readable", e.getMessage());
	}

	@Test
	@DisplayName("Test Read from file with unexpected data")
	void whenReadingFromFileWithUnexpectedData_thenIOExceptionIsThrown() throws URISyntaxException {
		URI uri = Objects.requireNonNull(StudentJsonReaderTest.class.getResource("/emptyFile")).toURI();
		Path path = Paths.get(uri);
		String emptyFilePath = path.toString();
		IOException e = Assertions.assertThrowsExactly(IOException.class, () -> StudentJsonReader.readFromFile(emptyFilePath));

		Assertions.assertEquals(
				"Unable to read data from file '" + emptyFilePath + "' or the file doesn't contain expected data",
				e.getMessage()
		);
	}
}
