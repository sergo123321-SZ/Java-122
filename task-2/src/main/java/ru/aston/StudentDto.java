package ru.aston;

import java.util.List;

public record StudentDto(String id, String name, List<BookDto> books) {
	public Student toModel() {
		return new Student(id, name, (books != null ? books.stream().map(BookDto::toModel).toList() : List.of()));
	}
}
