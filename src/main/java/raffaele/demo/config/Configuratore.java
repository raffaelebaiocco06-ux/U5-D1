package raffaele.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import raffaele.demo.entities.*;
import java.util.List;

@Configuration
public class Configuratore {

    @Bean
    public Pizza margherita() {
        return new Pizza("Margherita", 800, 7, List.of());
    }

    @Bean
    public Pizza prosciutto(Pizza margherita) {
        return new Pizza("Prosciutto", margherita.getCalorie() + Topping.PROSCIUTTO.getCalorie(), margherita.getPrezzo() + Topping.PROSCIUTTO.getPrezzo(), List.of(Topping.PROSCIUTTO));
    }
    @Bean
    public Pizza ananas(Pizza margherita) {
        return new Pizza("Ananas", margherita.getCalorie() + Topping.ANANAS.getCalorie(), margherita.getPrezzo() + Topping.ANANAS.getPrezzo(), List.of(Topping.ANANAS));
    }
    @Bean
    public Pizza salame(Pizza margherita) {
        return new Pizza("Salame", margherita.getCalorie() + Topping.SALAME.getCalorie(), margherita.getPrezzo() + Topping.SALAME.getPrezzo(), List.of(Topping.SALAME));
    }
    @Bean
    public Pizza funghi(Pizza margherita) {
        return new Pizza("Funghi", margherita.getCalorie() + Topping.FUNGHI.getCalorie(), margherita.getPrezzo() + Topping.FUNGHI.getPrezzo(), List.of(Topping.FUNGHI));
    }

    @Bean
    public Bevanda acqua() {
        return new Bevanda("Acqua", 0, 1.00);
    }

    @Bean
    public Bevanda limonata() {
        return new Bevanda("Limonata", 120, 2.50);
    }

    @Bean
    public Bevanda vino() {
        return new Bevanda("Vino", 150, 4.00);
    }
    @Bean
    public Menu menu(Pizza margherita, Pizza prosciutto, Pizza ananas, Pizza salame, Pizza funghi, Bevanda acqua, Bevanda limonata, Bevanda vino) {

        return new Menu(List.of(margherita, prosciutto, ananas, salame, funghi), List.of(acqua, limonata, vino));
    }

}
