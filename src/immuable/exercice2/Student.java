package immuable.exercice2;

import java.util.Date;
import java.util.Objects;

public final class Student {

	private final String name;
	private final Date birthDate;

	public Student(String name, Date birthDate) {
		this.name = name;
		this.birthDate = new Date(Objects.requireNonNull(birthDate).getTime());
	}

	public String getName() {
		return name;
	}

	public Date getBirthDate() {
		return new Date(birthDate.getTime());
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", birthDate=" + birthDate + "]";
	}
	
}
