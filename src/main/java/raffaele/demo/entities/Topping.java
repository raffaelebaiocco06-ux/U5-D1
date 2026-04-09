package raffaele.demo.entities;

public enum Topping {
    PROSCIUTTO(100, 1.50),
    ANANAS(80, 1.00),
    SALAME(150, 1.70),
    FUNGHI(60, 1.20),
    FORMAGGI(200, 3.20);

    private int calorie;
    private double prezzo;

    // Costruttore
    Topping(int calorie, double prezzo) {
        this.calorie = calorie;
        this.prezzo = prezzo;
    }

    // Getter
    public int getCalorie() {
        return calorie;
    }

    public double getPrezzo() {
        return prezzo;
    }
}
