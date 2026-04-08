package raffaele.demo.entities;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Tavolo {
    private int numero;
    private int capmax;
    private StatoTAv stato;
}
