public class Main {
    public static void main(String[] args)
    {
    Notatka notatka1 = new Notatka("lubie progframowac" , "trinign czyni mistrza");
    Notatka notatka2 = new Notatka("ucze sie", "... bo chce");
    notatka1.statystczne();
    notatka1.wypiszTytulITresc();
    notatka2.statystczne();
    notatka2.wypiszTytulITresc();
    }
}