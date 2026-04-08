package raffaele.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import raffaele.demo.entities.Menu;

import java.lang.annotation.Annotation;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

		/*AnnotationConfigApplicationContext ctx= new AnnotationConfigApplicationContext(DemoApplication.class);

		Menu menufromCtx =ctx.getBean(Menu.class);
		System.out.print(menufromCtx);*/






	}

}
