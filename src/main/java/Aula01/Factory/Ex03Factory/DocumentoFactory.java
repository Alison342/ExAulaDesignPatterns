package Aula01.Factory.Ex03Factory;

public class DocumentoFactory {

    public static Documento createNewDocumento(String tipoDocumento) {
        return switch (tipoDocumento) {
            case "contrato" -> new Contrato();
            case "notaFiscal" -> new NotaFiscal();
            case "recibo" -> new Recibo();
            default -> throw new IllegalArgumentException("Tipo Inválido");
        };
    }
}
