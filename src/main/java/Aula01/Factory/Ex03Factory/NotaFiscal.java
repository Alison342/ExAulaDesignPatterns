package Aula01.Factory.Ex03Factory;

public class NotaFiscal implements Documento {

    @Override
    public void assinar(String usuario) {
        System.out.println(String.format("Nota Fiscal assinada por: %s", usuario));
    }
}
