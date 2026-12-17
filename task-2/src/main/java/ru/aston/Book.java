package ru.aston;

import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.Objects;

public final class Book implements Comparable<Book> {
	private final String title;
	private final String author;
	private final int pages;
	private final int year;

	public Book(@NotNull String title, @NotNull String author, int pages, int year) {
		if (pages < 0 || year < 0) {
			throw new IllegalArgumentException("Pages or Year MUST be positive values");
		}

		this.title = Objects.requireNonNull(title, "Title MUST be provided");
		this.author = Objects.requireNonNull(author, "Author MUST be provided");
		this.pages = pages;
		this.year = year;
	}

	@Override
	public int hashCode() {
		return Objects.hash(title, author, pages, year);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Book otherBook)) {
			return false;
		}

		return Objects.equals(title, otherBook.title) &&
				Objects.equals(author, otherBook.author) &&
				pages == otherBook.pages &&
				year == otherBook.year;
	}

	@Override
	public String toString() {
		return "Book [title=" + title + ", author=" + author + ", pages=" + pages + ", year=" + year + "]";
	}

	@Override
	public int compareTo(@NotNull Book o) {
		return Comparator.comparing(Book::getTitle, Comparator.nullsLast(String::compareTo))
				.thenComparing(Book::getAuthor, Comparator.nullsLast(String::compareTo))
				.thenComparing(Book::getPages)
				.thenComparing(Book::getYear)
				.compare(this, o);
	}

	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public int getPages() {
		return pages;
	}

	public int getYear() {
		return year;
	}
}
