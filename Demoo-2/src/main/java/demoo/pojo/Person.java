package demoo.pojo;

import demoo.Demoo2Application;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class Person {
	private final Demoo2Application demoo2Application;

	private Car car;
	public Person(Car car, Demoo2Application demoo2Application) {
		System.out.println("person created");
		this.car=car;
		System.out.println("car created");
		this.demoo2Application = demoo2Application;
		
	}
	
	/*@Autowired
	Vehicle vehicle;*/

	/*public Person() {
		System.out.println("person created");
	}*/
	public void drive() {
		car.drive();
	}

	@Value(value = "${name}")
	private String personName;
	
	@Value(value = "${age}")
	private String personAge;

	public String getPersonName() {
		return personName;
	}

	public void setPersonName(String personName) {
		this.personName = personName;
	}

	public String getPersonAge() {
		return personAge;
	}

	public void setPersonAge(String personAge) {
		this.personAge = personAge;
	}
	
}

