package raffaele.demo.entities;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public abstract class Prodotto {
    private String nome;
    private int calorie;
    private double prezzo;

}
