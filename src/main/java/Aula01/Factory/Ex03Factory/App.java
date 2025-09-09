package Aula01.Factory.Ex03Factory;

public class App {
    public static void main(String[] args) {
        Documento contrato = DocumentoFactory.createNewDocumento("contrato");
        contrato.assinar("Alison");

        Documento notaFiscal = DocumentoFactory.createNewDocumento("notaFiscal");
        notaFiscal.assinar("Roberto");

        Documento recibo = DocumentoFactory.createNewDocumento("recibo");
        recibo.assinar("Júlia");
    }
}
