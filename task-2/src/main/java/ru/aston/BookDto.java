package ru.aston;

public record BookDto(String title, String author, int pages, int year) {
	public Book toModel() {
		return new Book(title, author, pages, year);
	}
}
