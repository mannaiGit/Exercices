package immuable.exercice4;

import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		List<String> myBooks = new ArrayList<>();
		myBooks.add("Clean Code");
		myBooks.add("Effective Java");

		Library lib = new Library("Tech Library", myBooks);
		System.out.println(lib);

		// tentative de modification externe
		myBooks.add("Spring in Action");
		System.out.println("Après modif de la liste externe: " + lib);

		// tentative via getter
		lib.getBooks().add("Java Concurrency in Practice"); // lève une exception
	}
}
