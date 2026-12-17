package ru.aston;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class StudentJsonReader {

	public static List<Student> readFromFile(@NotNull String filePath) throws IOException {
		Path path = Paths.get(filePath);

		if (!Files.exists(path) || !Files.isRegularFile(path) || !Files.isReadable(path)) {
			throw new IOException("Unable to read file '" + filePath + "'" + " ensure the file exists and is readable");
		}

		InputStream iStream = Files.newInputStream(path);
		ObjectMapper objectMapper = new ObjectMapper();
		List<StudentDto> dtoList = objectMapper.readValue(iStream, new TypeReference<>() {});
		if (dtoList == null || dtoList.isEmpty()) {
			throw new IOException("Unable to read data from file '" + filePath + "'" + " or the file doesn't contain expected data");
		}

		return dtoList.stream().map(StudentDto::toModel).toList();
	}

	static class StudentDto {
		public String id;
		public String name;
		public List<BookDto> books;

		public Student toModel() {
			return new Student(id, name, books.stream().map(BookDto::toModel).toList());
		}
	}

	static class BookDto {
		public String title;
		public String author;
		public int pages;
		public int year;

		public Book toModel() {
			return new Book(title, author, pages, year);
		}
	}
}
