package Aula01.Builder.Ex01Builder;

public class App {
    public static void main(String[] args) {
        Produto produto = new ProdutoBuilder()
                .cpu("Ryzen 5")
                .gpu("RTX 2080ti")
                .cpu("16GB")
                .ssd("1TB")
                .placaMae("Gigabyte")
                .cooler("Cooler Master")
                .build();

        System.out.println(produto);
    }
}
