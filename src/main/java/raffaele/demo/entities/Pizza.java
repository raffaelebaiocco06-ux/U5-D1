package raffaele.demo.entities;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
public class Pizza extends Prodotto {
  private List<Topping> toppings;

  public Pizza(String nome, int calorie, double prezzo, List<Topping> toppings) {
    super(nome, calorie, prezzo);
    this.toppings = toppings;
  }

}
