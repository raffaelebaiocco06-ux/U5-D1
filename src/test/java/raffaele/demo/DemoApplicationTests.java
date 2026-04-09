package raffaele.demo;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import raffaele.demo.entities.*;


import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class DemoApplicationTests {

	@Test
	void contextLoads() {
	}

	//5 test con uno parametrico
	@BeforeAll
	public static void initialSetup(){
		System.out.println("before all");
	}
	@AfterAll
	public static void cleanUp() {
		System.out.println("AFTER ALL");

	}
	@ParameterizedTest
	@DisplayName("test del costo coperto")
	@CsvSource({"2,2.5,5.0","5,2.0,10.0","0,3.0,0.0"})
	public void testasommaCoperto(int coperti,double costocoperti,double expected){
		System.out.println("test somma del coperto");
		Ordine o1= new Ordine();
		o1.setCoperti(coperti);
		o1.setCostocoperto(costocoperti);
		double risultato = o1.getTotaledelcoperto();
		assertEquals(expected, risultato);


	}

	@Autowired
	private Pizza margherita;

	@Autowired
	private Pizza salame;

	@Autowired
	private Bevanda acqua;

	@Autowired
	private Bevanda vino;


	@ParameterizedTest
	@DisplayName("test del costo totale dell'ordine")
	@CsvSource({
			"2, 2.5", // 2 coperti a 2.5€
			"5, 2.0", // 5 coperti a 2.0€
			"0, 3.0"  // 0 coperti a 3.0€
	})
	public void testasommaTotaleconto(int coperti,double costocoperti){
		Tavolo tav1 =new Tavolo(1, 4, StatoTAv.OCCUPATO);
		List<Prodotto> prodotti= List.of(margherita, salame, acqua, vino);

		double sommap=prodotti.stream().mapToDouble(Prodotto::getPrezzo).sum();
		double expectedTotale = sommap + (coperti * costocoperti);
		System.out.println("test somma del conto");
		Ordine o1= new Ordine(1, StatoOrd.IN_CORSO, 2, tav1, prodotti , LocalDateTime.now(), costocoperti);
		o1.setCoperti(coperti);
		o1.setCostocoperto(costocoperti);
		double risultatodelcoperto = o1.getTotaledelcoperto();
		double totale= o1.getTotale();
		assertEquals(expectedTotale,totale);



	}

}
