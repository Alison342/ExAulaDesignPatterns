package Aula01.Factory.Ex03Factory;

public class Contrato implements Documento {

    @Override
    public void assinar(String usuario) {
        System.out.println(String.format("Contrato assinado por: %s", usuario));
    }
}
