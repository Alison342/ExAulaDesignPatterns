package Aula01.Factory.Ex03Factory;

public class Recibo implements Documento {

    @Override
    public void assinar(String usuario) {
        System.out.println(String.format("Recibo assinado por: %s", usuario));
    }
}
