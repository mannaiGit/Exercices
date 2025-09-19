package immuable.exercice2;

import java.util.Date;

public class Main {

	public static void main(String[] args) {
		
		Date d = new Date();
        Student s = new Student("Abdelkader", d);

        System.out.println("Avant modification externe: " + s);

        // tentative de modification externe
        d.setTime(0);

        System.out.println("Après modification externe: " + s);

        // tentative de modification via getter
        Date bd = s.getBirthDate();
        bd.setTime(999999999L);

        System.out.println("Après modification via getter: " + s);

	}

}
