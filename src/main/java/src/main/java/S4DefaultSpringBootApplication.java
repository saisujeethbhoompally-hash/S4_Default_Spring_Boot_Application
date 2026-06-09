package src.main.java;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class S4DefaultSpringBootApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac=SpringApplication.run(S4DefaultSpringBootApplication.class, args);
		System.out.println(cac.getClass().getName()+ " is the implementation class name "+
		cac.getBeanDefinitionCount()+" is the total number of predefined classes loaded");
	}

}
