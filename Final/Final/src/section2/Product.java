
public class Product {
    private String name;
    private String license;
    private Double price;

    public Product(Builder builder) {
        this.name = builder.name;
        this.license = builder.license;
        this.price = builder.price;
    }

    public String displayInfor() {
        return name + "\nLicense: " + license + "\nPrice: " + price;
    }

    public static class Builder {
        private String name;
        private String license;
        private Double price;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setLicense(String license) {
            this.license = license;
            return this;
        }

        public Builder setPrice(Double price) {
            this.price = price;
            return this;
        }

        public Product build() {
            return new Product(this);
        }

    }
}
