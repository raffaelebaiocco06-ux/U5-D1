package raffaele.demo.entities;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Ordine {
 private int numeroordine;
 private StatoOrd stato;
 private int coperti;
 private Tavolo tavolo;
 private List<Prodotto> listaordine;
 private LocalDateTime oradiacquisizione;
 private double costocoperto;

 public double getTotale() {
  double totale = listaordine.stream().mapToDouble(Prodotto::getPrezzo).sum();

  double totcoperti = coperti * costocoperto;

  return totale + totcoperti;
 }
 public double getTotaledelcoperto() {

  double totcoperti = coperti * costocoperto;

  return totcoperti;
 }
}
