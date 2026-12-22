package ru.aston;

import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Student implements Comparable<Student> {
	private final String id;
	private final String name;
	private final List<Book> books;


	public Student(@NotNull String id, @NotNull String name, @NotNull List<Book> books) {
		this.id = Objects.requireNonNull(id, "ID MUST be provided");
		this.name = Objects.requireNonNull(name, "Name MUST be provided");
		this.books = List.copyOf(Objects.requireNonNull (books, "Books MUST be provided"));
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name, books);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Student otherStudent)) {
			return false;
		}

		return Objects.equals(id, otherStudent.id) && Objects.equals(name, otherStudent.name) && Objects.equals(books, otherStudent.books);
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", books=" + books + "]";
	}

	@Override
	public int compareTo(@NotNull Student o) {
		return Comparator.comparing(Student::getId, Comparator.nullsLast(String::compareTo))
				.thenComparing(Student::getName, Comparator.nullsLast(String::compareTo))
				.compare(this, o);
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public List<Book> getBooks() {
		return List.copyOf(books);
	}
}
