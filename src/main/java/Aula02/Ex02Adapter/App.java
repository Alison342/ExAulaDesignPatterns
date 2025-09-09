package Aula02.Ex02Adapter;

public class App {
    public static void main(String[] args) {

        ImpressoraAntiga impressoraAntiga = new ImpressoraAntiga();
        NovaImpressora novaImpressora = new ImpressoraAntigaAdapter(impressoraAntiga);

        novaImpressora.imprimirDocumento("Lorem ipsum dolor sit amet, consectetur adipiscing elit.  \n" +
                "Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.  \n" +
                "Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris.  \n" +
                "Nisi ut aliquip ex ea commodo consequat.  \n" +
                "Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore.");
    }
}
