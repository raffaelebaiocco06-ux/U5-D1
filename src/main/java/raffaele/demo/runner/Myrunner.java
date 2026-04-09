package raffaele.demo.runner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import raffaele.demo.entities.*;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class Myrunner implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(Myrunner.class);

    private final Menu menu;
    private final Pizza margherita;
    private final Pizza salame;
    private final Bevanda acqua;
    private final Bevanda vino;

    @Value("${costo.coperto}")
    private double costoCoperto;
    @Value("${pizzeria.nome}")
     private String nomepizzeria;

    public Myrunner(Menu menu, @Qualifier("margherita") Pizza margherita, @Qualifier("salame") Pizza salame, @Qualifier("acqua") Bevanda acqua, @Qualifier("vino") Bevanda vino) {
        this.menu = menu;
        this.margherita = margherita;
       this.salame=salame;
        this.acqua = acqua;
        this.vino = vino;
    }

    @Override
    public void run(String... args) {

        logger.info(" MENU ");

        logger.info("Pizze:");menu.getPizze().forEach(p -> logger.info("Nome: {} , Calorie: {} , Prezzo: {}", p.getNome(), p.getCalorie(), p.getPrezzo()));

        logger.info("Bevande:");
        menu.getBevande().forEach(b -> logger.info("Nome: {} , Calorie: {} , Prezzo: {}", b.getNome(), b.getCalorie(), b.getPrezzo()));

        Tavolo tavolo1 = new Tavolo(1, 4, StatoTAv.OCCUPATO);

       // Ordine ordine = new Ordine(1, StatoOrd.IN_CORSO, 2, tavolo1, List.of(margherita, salame, acqua, vino), LocalDateTime.now(), costoCoperto);
        Ordine ordine = new Ordine( 2,StatoOrd.IN_CORSO,4,tavolo1,List.of(margherita, salame, salame ,acqua, vino), LocalDateTime.now(), costoCoperto);
        logger.info(" ORDINE "+ nomepizzeria);
        logger.info("Numero ordine: {}", ordine.getNumeroordine());
        logger.info("Stato ordine: {}", ordine.getStato());
        logger.info("Tavolo: {}", ordine.getTavolo());
        logger.info("Coperti: {}", ordine.getCoperti());
        logger.info("Ora acquisizione: {}", ordine.getOradiacquisizione());
        logger.info("Elementi ordinati: {}", ordine.getListaordine());
        logger.info("Totale coperto: {}", ordine.getTotaledelcoperto());
        logger.info("Totale ordine: {}", ordine.getTotale());
    }
}
