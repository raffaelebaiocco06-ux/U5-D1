package raffaele.demo.entities;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
public class Bevanda extends Prodotto{
    public Bevanda(String nome, int calorie, double prezzo) {
        super(nome, calorie, prezzo);
    }
}
