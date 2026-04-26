import java.util.Objects;
public class ProduktMenu {
    private String kod, nazwa, kategoria;
    private double cena;
    private static int liczbaProduktow = 0;
    public ProduktMenu(String kod, String nazwa, double cena, String kategoria) {
        this.kod = kod; this.nazwa = nazwa; this.cena = cena; this.kategoria = kategoria;
        liczbaProduktow++;
    }
    public static int getLiczbaProduktow() { return liczbaProduktow; }
    public double getCena() { return cena; }
    @Override
    public String toString() { return kod + ": " + nazwa + " (" + cena + " PLN)"; }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProduktMenu)) return false;
        return Objects.equals(kod, ((ProduktMenu) o).kod);
    }
}