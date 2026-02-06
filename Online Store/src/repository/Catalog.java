package repository;

import java.util.ArrayList;
import java.util.List;

import domain.Product;

public class Catalog implements ProductStorage {
    private static List<Product> productsInCatalog = new ArrayList<>();

    public static void add(Product product) {
        productsInCatalog.add(product);
        Database.addProduct(product);
    }

    public static void remove(Product product) {
        productsInCatalog.remove(product);
    }

    public static void display() {
        /*
        System.out.println("CATALOG\n");
        for (int i = 0; i < productsInCatalog.size(); i++) {
            System.out.println("----- " + (i + 1) + " -----");
            System.out.println(productsInCatalog.get(i).toString());
            System.out.println(" ");
        }

         */

        System.out.println("CATALOG\n");
        for (Product product : productsInCatalog) {
            System.out.println("----- " + (product.getId()) + " -----");
            System.out.println(product.toString());
            System.out.println(" ");
        }
    }

    public static void insertStarterPack() {
        // Tech & Gadgets
        Catalog.add(new Product.Builder("Luminal ANC Headphones")
                .price(249.00)
                .description("Over-ear wireless headphones with industry-leading noise cancellation and 40-hour battery life.")
                .stock(3)
                .build());


        Catalog.add(new Product.Builder("PixelPoint Stylus Pen")
                .price(45.00)
                .description("A high-precision digital pen compatible with all capacitive touchscreens. Perfect for artists.")
                .stock(12)
                .build());

        Catalog.add(new Product.Builder("VoltStream Power Bank")
                .price(59.99)
                .description("20,000mAh portable charger with dual USB-C ports and solar-charging backup.")
                .stock(25)
                .build());

// Home & Lifestyle
        Catalog.add(new Product.Builder("Aura Mist Humidifier")
                .price(38.50)
                .description("Ultrasonic cool mist humidifier with integrated LED mood lighting and essential oil diffuser.")
                .stock(8)
                .build());

        Catalog.add(new Product.Builder("Nordic Minimalist Desk")
                .price(320.00)
                .description("Sustainably sourced oak wood desk with a hidden cable management tray.")
                .stock(2)
                .build());

        Catalog.add(new Product.Builder("HydroPeak Steel Bottle")
                .price(28.00)
                .description("Insulated 32oz water bottle that keeps drinks ice-cold for up to 24 hours.")
                .stock(50)
                .build());

// Apparel & Accessories
        Catalog.add(new Product.Builder("Urban Nomad Backpack")
                .price(85.00)
                .description("Weatherproof roll-top backpack with a padded 16 inch laptop sleeve and anti-theft pocket.")
                .stock(15)
                .build());

        Catalog.add(new Product.Builder("EverSoft Organic Tee")
                .price(22.00)
                .description("Pre-shrunk, 100% organic cotton t-shirt available in six earthy tones.")
                .stock(100)
                .build());

        Catalog.add(new Product.Builder("TerraStep Trail Shoes")
                .price(115.00)
                .description("Lightweight, breathable hiking shoes with high-traction rubber outsoles.")
                .stock(10)
                .build());

// Kitchen & Dining
        Catalog.add(new Product.Builder("Ceramic Pour-Over Set")
                .price(42.00)
                .description("Elegant hand-glazed ceramic dripper and glass carafe for the perfect morning brew.")
                .stock(7)
                .build());

        Catalog.add(new Product.Builder("ZestPro Chef's Knife")
                .price(74.95)
                .description("8-inch forged stainless steel blade with an ergonomic walnut wood handle.")
                .stock(4)
                .build());

        Catalog.add(new Product.Builder("EcoSpin Salad Spinner")
                .price(19.00)
                .description("BPA-free large capacity spinner with a quick-stop brake button.")
                .stock(30)
                .build());

// Wellness & Hobby
        Catalog.add(new Product.Builder("ZenMat Pro Yoga Mat")
                .price(65.00)
                .description("Extra-thick, non-slip eco-friendly rubber mat with alignment markings.")
                .stock(20)
                .build());

        Catalog.add(new Product.Builder("Bloom & Grow Starter Kit")
                .price(34.00)
                .description("Indoor herb garden kit including seeds for basil, parsley, mint, and cilantro.")
                .stock(14)
                .build());

        Catalog.add(new Product.Builder("GlowRite Neon Sign")
                .price(89.00)
                .description("Customizable LED neon sign for home offices or gaming setups.")
                .stock(5)
                .build());
    }

    public static Product get(int productNum) {
        return productsInCatalog.get(productNum);
    }
}
