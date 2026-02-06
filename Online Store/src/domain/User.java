package domain;

import java.util.ArrayList;
import java.util.List;

public class User extends BaseEntity implements Buyer {
    private final String login;
    private final String password;
    private List<String> deliveryAddresses = new ArrayList<>();
    private List<Product> orderHistory = new ArrayList<>();
    private boolean admin = false;

    private final int id;
    private static int nextId = 1;



    public User(String login, String password) {
        this.login = login;
        this.password = password;

        if (login.equals("Alisher") && password.equals("67696769")) {
            this.admin = true;
        }

        this.id = nextId++;
    }

    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }
    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        String addresses = "\n";
        try {
            for (int i = 0; i < deliveryAddresses.size(); i++) {
                addresses += "    " + (i + 1) + ". " + deliveryAddresses.get(i) + "\n";
            }
        } catch (NullPointerException ignored) {}

        StringBuilder censoredPassword = new StringBuilder(" ");
        for (char c : password.toCharArray()) {
            censoredPassword.append("*");
        }
        return "    Login: " + login +
                "\n    Password: " + censoredPassword +
                "\n    Delivery Addresses: " + (addresses.equals("\n") ? "none" : addresses);
    }

    @Override
    public void addAddress(String address) {
        deliveryAddresses.add(address);
    }

    @Override
    public void deleteAddress(String address) {
        deliveryAddresses.remove(address);
    }
    public List<String> getAddresses() {
        return deliveryAddresses;
    }

    public boolean isAdmin() {
        return admin;
    }
}
