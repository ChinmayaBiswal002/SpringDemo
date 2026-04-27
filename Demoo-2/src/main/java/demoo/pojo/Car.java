package demoo.pojo;

import org.springframework.stereotype.Component;

import demoo.Demoo2Application;

@Component
public class Car implements Vehicle{
	public Car() {
		System.out.println("car created...");
	}

	@Override
	public void drive() {
		System.out.println("car has started!!!");
		
	}

}
