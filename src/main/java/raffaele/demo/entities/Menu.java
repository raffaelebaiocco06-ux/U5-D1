package raffaele.demo.entities;

import lombok.*;

import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Menu {
     private List<Pizza> pizze;
    private List<Bevanda> bevande;
}
