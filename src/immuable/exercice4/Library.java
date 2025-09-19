package immuable.exercice4;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Library {

	private final String name;
	private final List<String> books;

	public Library(String name, List<String> books) {

		this.name = name;
		this.books = Collections.unmodifiableList(List.copyOf(Objects.requireNonNull(books, "Books cannot be null")));
	}

	public String getName() {
		return name;
	}

	public List<String> getBooks() {
		return books;
	}

	@Override
	public String toString() {
		return "Library [name=" + name + ", books=" + books + "]";
	}

}
