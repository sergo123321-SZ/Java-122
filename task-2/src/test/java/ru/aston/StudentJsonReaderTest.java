package ru.aston;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

public class StudentJsonReaderTest {
	@Test
	@DisplayName("Test Reading from JSON")
	void whenReadingFromValidJsonFile_thenStudentsAreParsedCorrectly() {
		List<Student> students;
		try {
			students = StudentJsonReader.readFromFile("Data/students.json");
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
						new Book("Капитанская дочка", "Капитанская дочка", 192, 1836)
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
	void whenReadingFromFileWithUnexpectedData_thenIOExceptionIsThrown() {
		IOException e = Assertions.assertThrowsExactly(IOException.class, () -> StudentJsonReader.readFromFile("Data/emptyFile"));

		Assertions.assertEquals("Unable to read data from file 'Data/emptyFile' or the file doesn't contain expected data", e.getMessage());
	}
}
