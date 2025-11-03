/**
 * nazwa klasy: Notatka
 * opis: klasa przeznaczona do robienia notatek
 * pola: LicznikNotatek- pole numeryczne przechowujące liczbe notatek
 * Identyfikator - pole numeryczne przechowujące unikatowyh numer notatki
 *TytulNotatki - pole tekstowe praechowujjące tytuł notanki
 * TrescNotatki - pole tekstowe praechowujjące tresc notanki
 * autro: 00000000000
 */
public class Notatka {
    private static int LicznikNotatek;
    private int Identyfikator;
    protected String TytulNotatki;
    private String TrescNotatki;

    public Notatka(String tytulNotatki, String trescNotatki) {
        LicznikNotatek++;
        Identyfikator = LicznikNotatek;
        TytulNotatki = tytulNotatki;
        TrescNotatki = trescNotatki;
    }

    public void wypiszTytulITresc(){
        System.out.println("Tytuł =" + TytulNotatki + " Tresc Notataki=" + TrescNotatki);
    }
    public void statystczne() {
        System.out.println(TytulNotatki+", "+TrescNotatki+", "+LicznikNotatek+", "+Identyfikator);
    }

}
