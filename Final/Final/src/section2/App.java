public class App {
    public static void main(String[] args) {
        Product product1 = new Product.Builder()
                .setName("Product 1: Medicine")
                .setLicense("Medicine License")
                .setPrice(68.9).build();

        Product product2 = new Product.Builder()
                .setName("Product 2: Toy")
                .setLicense("Toy License")
                .setPrice(2.5).build();

        System.out.println(product1.displayInfor());
        System.out.println(product2.displayInfor());
    }
}
