package section2_builder;

public class Main {
    public static void main(String[] args) {
        Product product1 = new Product.ProductBuilder()
                .setName("Product 1: Medicine")
                .setLicense("Medicine License")
                .setPrice(68.9)
                .build();

        Product product2 = new Product.ProductBuilder()
                .setName("Product 2: Toy")
                .setLicense("Toy License")
                .setPrice(2.5)
                .build();

        System.out.println("Instance 1");
        product1.displayInfor();
        System.out.println();
        System.out.println("Instance 2");
        product2.displayInfor();
    }
}
