public class KlientKawiarni {
    private int id;
    private String imie, nazwisko, email;
    public KlientKawiarni(int id, String imie, String nazwisko, String email) {
        this.id = id; this.imie = imie; this.nazwisko = nazwisko; this.email = email;
    }
    @Override
    public String toString() { return imie + " " + nazwisko + " (ID: " + id + ")"; }
}