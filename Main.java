public class Main {
    public static void main(String[] args) {
        ProduktMenu p1 = new ProduktMenu("K-01", "Espresso", 9.0, "kawa");
        KlientKawiarni k = new KlientKawiarni(100, "Julia", "Mazur", "j@mail.pl");
        Zamowienie z = new Zamowienie(k);
        z.dodaj(p1);
        System.out.println(z);
        System.out.println("Suma: " + z.suma());
    }
}