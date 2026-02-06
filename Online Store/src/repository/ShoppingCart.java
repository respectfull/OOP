package repository;

import domain.Product;

import java.util.*;

public class ShoppingCart implements ProductStorage {
    //private static List<Product> productList = new ArrayList<>();
    private static HashMap<Product, Integer> productList = new HashMap<>(); // product, productAmount

    public static Set<Product> getProductSet() {
        return productList.keySet();
    }
    public static void minusAmount(Product product, int amount) {
        int oldAmount = productList.get(product);
        productList.replace(product, oldAmount - amount);
    }

    public static void put(Product product, Integer integer) {
        productList.put(product, integer);
    }

    public static void remove(Product product, Integer integer) {
        productList.remove(product, integer);
    }

    public static boolean isEmpty() {
        return productList.isEmpty();
    }

    public static Set<Product> keySet() {
        return productList.keySet();
    }

    public static Integer get(Product product) {
        return productList.get(product);
    }
    /*
    public static List<Product> getProductList() {
        return productList;
    }
    */
    public static HashMap<Product, Integer> getProductList() {
        return productList;
    }

    //public double interimAmount() {};
}
