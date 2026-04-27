package demoo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import demoo.pojo.Person;

@SpringBootApplication
public class Demoo2Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext run=SpringApplication.run(Demoo2Application.class, args);
        Person per=run.getBean(Person.class);
      System.out.println("person name : " +per.getPersonName() +" age : "+per.getPersonAge());
	}

}
