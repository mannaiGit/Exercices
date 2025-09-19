package immuable.exercice1;

public class Main {

	public static void main(String[] args) {
		Person person = new Person("Abdelkader", 38);
		//person.name = "kader"; // la proprieté name n'est pas modifiable directement donc bien immuable
		System.out.println(person.toString());
		
		// pour modifier le nom, il faut créer un nouveau objet
		
		Person person2 = new Person("Kader", 36);
		
		System.out.println(person2.toString());

	}

}
