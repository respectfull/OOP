package domain;
import builder.BuilderInterface;

public class Product extends BaseEntity implements ShopProduct {
    private String name;
    private String description;
    private double price;
    private int stock;
    private final int id;

    private Product(Builder builder) {
        this.name = builder.name;
        this.description = builder.description;
        this.price = builder.price;
        this.stock = builder.stock;
        this.id = builder.id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public boolean isStockAvailable() {
        return stock > 0;
    }


    @Override
    public String toString() {
        return "Name: " + name +
                "\nPrice: $" + price +
                "\nDescription: " + description +
                "\n" + (stock > 0 ? "Available" : "Not available") +
                "\nStock: " + stock +
                "\nId: " + id;
    }


    public static class Builder implements BuilderInterface {
        private String name;
        private String description;
        private double price;
        private int stock;
        private static int idCounter = 0;
        private int id;

        public Builder(String name) {
            this.name = name;
            idCounter++;
            this.id = idCounter;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder price(double price) {
            this.price = price;
            return this;
        }

        public Builder stock(int stock) {
            this.stock = stock;
            return this;
        }

        public Product build() {
            return new Product(this);
        }
    }
}
