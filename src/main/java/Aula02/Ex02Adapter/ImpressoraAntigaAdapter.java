package Aula02.Ex02Adapter;

public class ImpressoraAntigaAdapter implements NovaImpressora {

    private ImpressoraAntiga impressoraAntiga;

    public ImpressoraAntigaAdapter(ImpressoraAntiga impressoraAntiga) {
        this.impressoraAntiga = impressoraAntiga;
    }

    @Override
    public void imprimirDocumento(String doc) {
        System.out.println("Rodando adapter...");
        impressoraAntiga.printar(doc);
    }
}
