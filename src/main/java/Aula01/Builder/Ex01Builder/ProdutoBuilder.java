package Aula01.Builder.Ex01Builder;

public class ProdutoBuilder {

    private Produto produto;

    public ProdutoBuilder() {
        produto = new Produto();
    }

    public ProdutoBuilder cpu(String cpu) {
        produto.setCpu(cpu);
        return this;
    }

    public ProdutoBuilder gpu(String gpu) {
        produto.setGpu(gpu);
        return this;
    }

    public ProdutoBuilder ram(String ram) {
        produto.setRam(ram);
        return this;
    }

    public ProdutoBuilder ssd(String ssd) {
        produto.setSsd(ssd);
        return this;
    }

    public ProdutoBuilder placaMae(String placaMae) {
        produto.setPlacaMae(placaMae);
        return this;
    }

    public ProdutoBuilder cooler(String cooler) {
        produto.setCooler(cooler);
        return this;
    }

    public Produto build() {
        return produto;
    }
}
