package repository;

import exception.InvalidPasswordException;
import exception.UserOverwritingException;
import domain.Product;
import domain.User;
import domain.Order;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

public class Database implements OrderStorage, UserStorage, ProductStorage {
    private static HashMap<String, User> users = new HashMap<>(); // login, user
    private static HashMap<Integer, Product> products = new HashMap<>(); //id, product
    private static HashMap<Order, User> orders = new HashMap<>();

    public static HashMap<String, User> getUsers() {
        return users;
    }
    public static HashMap<Integer, Product> getProducts() {
        return products;
    }

    public static void addOrder(User user, Order order) {
        orders.put(order, user);
    }
    public static void deleteOrder(User user, Order order) {
        orders.remove(order, user);
    }

    public static HashMap<Order, User> getOrders() {
        return orders;
    }
    public static User get(Order order) {
        return orders.get(order);
    }

    public static Set<Order> keySet() {
        return orders.keySet();
    }

    public static void addProduct(Product product) {
        products.put(products.size(), product);
    }

    public static void registerUser(String password, String login) throws UserOverwritingException {
        if (users.get(login) != null) {
            throw new UserOverwritingException(login);
        }
        users.put(login, new User(login, password));
    }

    public static User getUser(String login) {
        return users.get(login);
    }
    public static Product getProduct(Integer id) {
        return products.get(id);
    }

    public static User login(String login, String password) {
        if (!(users.get(login).getPassword().equals(password))) {
            throw new InvalidPasswordException();
        }
        return users.get(login);
    }

    public static void insertStarterPack() {
        for (int i = 0; i < 15; i++) {
            products.put(i, Catalog.get(i));
        }
    }

    public static Collection<Product> getProductCollection() {
        return products.values();
    }
}
