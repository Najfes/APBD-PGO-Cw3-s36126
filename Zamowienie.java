import java.util.ArrayList;
public class Zamowienie {
    private static int licznik = 1;
    private int nr;
    private KlientKawiarni kl;
    private ArrayList<ProduktMenu> produkty = new ArrayList<>();
    public Zamowienie(KlientKawiarni kl) { this.nr = licznik++; this.kl = kl; }
    public void dodaj(ProduktMenu p) { produkty.add(p); }
    public double suma() { return produkty.stream().mapToDouble(ProduktMenu::getCena).sum(); }
    @Override
    public String toString() { return "Zamowienie nr " + nr + " dla " + kl + ", produkty: " + produkty.size(); }
}