package app;

import exception.UserOverwritingException;
import repository.Catalog;
import domain.Product;
import repository.ShoppingCart;
import domain.User;
import domain.Order;
import exception.InvalidChoiceException;

import java.util.InputMismatchException;
import repository.Database;
import service.Checker;

import service.InputService;
import service.enums.*;

public class Main {

    static User currentUser;

    public static boolean isNotEntered() {
        return currentUser == null;
    }
    public static void space() {
        for (int i = 0; i < 20; i++)
            System.out.println("\n");
    }

    public static void main(String[] args) throws Exception {
        Catalog.insertStarterPack();
        Database.insertStarterPack();

        Database.registerUser("67696769", "Alisher");

        mainPage(" ");
    }

    public static void loginPage(String message) throws Exception {
        space();
        System.out.println(message + "\n");

        System.out.println("Login: ");
        String login = InputService.stringInput();
        System.out.println("Password: ");
        String password = InputService.stringInput();

        while (true) {
            try {
                currentUser = Database.login(login, password);
                break;
            } catch (Exception e) {
                mainPage("Invalid login or password");
            }
        }

        mainPage(" ");
    }


    private static void mainPage(String message) throws Exception {
        while (true) {
            space();
            System.out.println(message + "\n");

            System.out.println("ONLINE STORE\n");

            System.out.println("1. View catalog");
            if (isNotEntered()) {
                System.out.println("2. Create account");
                //profilePage();
                System.out.println("3. Login");
            } else {
                System.out.println("Your account: ");
                System.out.print(currentUser.toString());
                //createProfilePage();
                System.out.println("\n2. Leave from account");
                System.out.println("3. Add/Delete address");
                System.out.println("4. My orders");
            }
            System.out.println("\nEXIT");

            int choice = InputService.intInput(4);
            if (choice == 0) {
                mainPage("Write an appropriate input!");
                return;
            }
            System.out.println(" ");

            switch (choice) {
                case 1:
                    catalogPage(" ");
                    break;
                case 2:
                    if (isNotEntered()) {
                        createAccountPage(" ");
                    } else {
                        currentUser = null;
                        System.out.println("You left from account");
                        mainPage(" ");
                        break;
                    }
                    break;
                case 3:
                    if (!isNotEntered()) {
                        addressPage(" ");
                    }
                    loginPage(" ");
                    break;
                case 4:
                    if (isNotEntered()) {
                        throw new InvalidChoiceException(choice);
                    }

                    ordersPage(" ");
                    break;
                default:

                    //CHECK EXIT
            }
        }
    }

    private static void catalogPage(String message) throws Exception {
        space();
        System.out.println(message + "\n");

        Catalog.display();

        System.out.println("1. Add an item to cart");
        System.out.println("2. Go to cart");
        System.out.println("3. Back");

        try {
            if (currentUser.isAdmin()) {
                System.out.println("4. Manage catalog");
            }
        } catch (NullPointerException ignored) {}

        int choice = InputService.intInput(4);
        if (choice == 0) {
            catalogPage("Write an appropriate input!");
            return;
        }
        System.out.println(" ");

        switch (choice) {
            case 1:
                if (isNotEntered()) {
                    mainPage("You have to log in");
                    break;
                }
                addToCartPage(" ");
                break;
            case 2:
                if (isNotEntered()) {
                    mainPage("You have to log in");
                    break;
                }
                cartPage(" ");
                break;
            case 3:
                mainPage(" ");
                break;
            case 4:
                if (!currentUser.isAdmin()) {
                    throw new InvalidChoiceException(choice);
                }
                catalogManager(" ");
                break;
            default:
                throw new InvalidChoiceException(choice);
        }

    }

    private static void catalogManager(String message) throws Exception {
        space();
        System.out.println(message + "\n");

        Catalog.display();
        System.out.println("1. Add product");
        System.out.println("2. Delete product");
        System.out.println("3. Return");

        int choice = InputService.intInput(3);
        if (choice == 0) {
            catalogManager("Write an appropriate input!");
            return;
        }
        switch (choice) {
            case 1:
                addProductAdmin(" ");
                break;
            case 2:
                deleteProductAdmin(" ");
                break;
            case 3:
                catalogPage(" ");
                break;
            default:
                throw new InvalidChoiceException(choice);
        }
    }

    private static void deleteProductAdmin(String message) throws Exception {
        //space();
        System.out.println(message + "\n");

        System.out.println("Enter product id:");
        int productId = Checker.intInput();
        if (productId == 0) {
            deleteProductAdmin("Write an appropriate input!");
            return;
        }

        Catalog.remove(Database.getProduct(--productId));
        catalogManager("You deleted a product");
    }

    private static void addProductAdmin(String message) throws Exception {
        //space();
        System.out.println(message + "\n");

        System.out.println("Enter product information:");
        System.out.println("Name: ");
        InputService.stringInput();
        String name = InputService.stringInput();

        System.out.println("Description: ");
        String description = InputService.stringInput();

        System.out.println("Price: ");
        double price = InputService.doubleInput();

        System.out.println("Stock: ");
        int stock = InputService.intInput();
        if (stock == 0) {
            addProductAdmin("Write an appropriate input!");
        }

        Catalog.add(new Product.Builder(name)
                .description(description)
                .price(price)
                .stock(stock)
                .build());

        catalogManager("You added a new product to the catalog");
    }

    private static void addToCartPage(String message) throws Exception {
        //space();
        System.out.println(message + "\n");

        while (true) {
            System.out.print("('STOP' if you're done) Enter the id of item you want to add to your cart: ");
            String temp = InputService.stringInput();
            int productId;
            if (temp.equals("STOP")) {
                break;
            } else {
                productId = Integer.parseInt(temp);
            }

            System.out.print("Enter amount: ");
            int productAmount = InputService.intInput();
            if (productAmount == 0) {
                addToCartPage("Write an appropriate input!");
            }

            /*
            if (productAmount > Catalog.get(productId - 1).getStock()) {
                cartPage("Such amount isn't available yet");
                return;
            }
            */
            //System.out.println(productAmount);
            //System.out.println(Catalog.get(productId - 1).getStock());

            try {
                if (productAmount > Catalog.get(productId - 1).getStock()) {
                    cartPage("Such amount isn't available yet");
                    throw new IndexOutOfBoundsException();
                }
                ShoppingCart.put(Catalog.get(productId - 1), productAmount);
            } catch (IndexOutOfBoundsException e) {
                cartPage("Such amount isn't available yet");
                return;
            }
        }

        cartPage(" ");
    }

    public static void cartPage(String message) throws Exception {
        space();
        System.out.println(message + "\n");

        for (Product product : ShoppingCart.getProductSet()) {
            ShoppingCart.remove(product, 0);
        }

        System.out.println("Your cart:");

        if (ShoppingCart.isEmpty()) {
            System.out.println("Empty\n");
        } else {
            for (Product product : ShoppingCart.keySet()) {
                System.out.println("-----   -----");
                System.out.println(product.toString());
                System.out.println("Amount: " + ShoppingCart.get(product));
                System.out.println(" ");
            }
        }
        System.out.println("1. Return");
        System.out.println("2. Delete products");
        System.out.println("3. Go to purchasing");

        int choice = InputService.intInput(4);
        if (choice == 0) {
            cartPage("Write an appropriate input!");
            return;
        }
        switch (choice) {
            case 1:
                mainPage(" ");
                break;
            case 2:
                deleteProductsPage(" ");
                break;
            case 3:
                if (currentUser.getAddresses().isEmpty()) {
                    cartPage("You have to insert at least one address on your account!");
                    return;
                }
                purchasingPage(" ");
                break;
            default:
                throw new InvalidChoiceException(choice);
        }

    }

    public static void deleteProductsPage(String message) throws Exception {
        space();
        System.out.println(message + "\n");

        while (true) {
            System.out.println("('STOP' if you're done) product id: ");
            String temp = InputService.stringInput();
            if (temp.equals("STOP")) {
                break;
            }
            int productId = Integer.parseInt(temp);
            System.out.println("Enter amount: ");
            int productAmount = InputService.intInput();
            if (productAmount == 0) {
                deleteProductsPage("Write an appropriate input!");
                return;
            }

            try {
                int t = ShoppingCart.get(Database.getProduct(productId - 1));
                if (t <= productAmount) {
                    ShoppingCart.minusAmount(Database.getProduct(productId - 1), t);
                    break;
                }
                ShoppingCart.minusAmount(Database.getProduct(productId - 1), productAmount);
            } catch (Exception ignored) {
                cartPage("Something went wrong");
                break;
            }
        }

        cartPage(" ");
    }
/*
    public static void profilePage() {
        System.out.println("Your account:");

        System.out.println("1. Add new address");

        insertAddresses(user);
    }
*/
    public static void createAccountPage(String message) throws Exception {
        space();
        System.out.println(message + "\n");

        System.out.println("Creating account");

        System.out.println("Login: ");
        String login;
        while (true) {
            login = InputService.stringInput();
            if (Checker.loginIsProper(login)) {
                break;
            } else {
                System.out.println("Your login should be at least 4 symbols, and consisting of Lower and Upper case letters");
            }
        }


        System.out.println("Password: ");
        String password;
        while (true) {
            password = InputService.stringInput();
            if (Checker.passwordIsProper(password)) {
                break;
            } else {
                System.out.println("Your password should be at least 8 symbols, and consisting of at least one letter and digit");
            }
        }

        while (true) {
            try {
                Database.registerUser(password, login);
                break;
            } catch (UserOverwritingException e) {
                break;
            }
        }

        mainPage("User with such login already exists");

        //System.out.println(repository.Database.getUsers());
/*
        System.out.print("Account is created.\nNow, full delivery addresses, start writing an address in one line.\nEnter \"STOP\" if you're done.");
        insertAddresses(user);

        System.out.println("Account has been successfully created.");

 */
    }



    public static void addressPage(String message) throws Exception {
        space();
        System.out.println(message + "\n");

        if (currentUser == null) {
            throw new NullPointerException();
        }

        System.out.println("1. Insert new address");
        System.out.println("2. Delete address");

        int choice = InputService.intInput();
        if (choice == 0) {
            addressPage("Write an appropriate input!");
            return;
        }
        switch(choice) {
            case 1:
                System.out.println("Write down a new address:");

                String newAddress = InputService.stringInput();
                try {
                    currentUser.addAddress(newAddress);
                } catch (Exception e) {
                    break;
                }
                System.out.println("New address has been successfully added");
                mainPage(" ");
                break;
            case 2:
                System.out.println("Write down an address to delete:");

                InputService.stringInput();
                String deleteAddress = InputService.stringInput();
                try {
                    currentUser.deleteAddress(deleteAddress);
                } catch (Exception e) {
                    break;
                }
                mainPage(" ");
                break;
            default:
                throw new InvalidChoiceException(choice);
        }
        mainPage("Something went wrong");
    }

    public static void purchasingPage(String message) throws Exception {
        space();
        System.out.println(message + "\n");

        double price = 0;
        for (Product product : ShoppingCart.getProductSet()) {
            price += product.getPrice() * ShoppingCart.get(product);
        }

        System.out.println("Total: $" + price);
        System.out.println("Choose your address: ");

        for (int i = 0; i < currentUser.getAddresses().size(); i++) {
            System.out.println((i + 1) + " " + currentUser.getAddresses().get(i));
        }

        int choice;
        try {
            choice = InputService.intInput();
            if (choice == 0) {
                throw new InputMismatchException();
            }
            String t = currentUser.getAddresses().get(choice - 1);
        } catch (InputMismatchException e) {
            cartPage("There is no such option!");
            return;
        }
        System.out.println("Choose a payment method:");
        System.out.println("1. Cash");
        System.out.println("2. Card");
        System.out.println("3. Paypal");
        System.out.println("4. Crypto");
        PaymentMethod paymentMethod;

        int choice1 = InputService.intInput();
        if (choice1 == 0) {
            purchasingPage("Write an appropriate input!");
            return;
        }

        paymentMethod = switch (choice1) {
            case 1 -> PaymentMethod.CASH;
            case 2 -> PaymentMethod.CARD;
            case 3 -> PaymentMethod.PAYPAL;
            case 4 -> PaymentMethod.CRYPTO;
            default -> throw new InvalidChoiceException(choice1);
        };

        try {
            Order order = new Order(ShoppingCart.getProductSet(), currentUser, currentUser.getAddresses().get(choice - 1), paymentMethod);
        } catch (Exception e) {
            cartPage("Something went wrong!");
            return;
        }

        //System.out.println(Database.getOrders());
        mainPage("You have made an order!");
    }

    public static void ordersPage(String message) throws Exception {
        space();
        System.out.println(message + "\n");
        System.out.println("Your orders: \n");

        for (Order order : Database.keySet()) {
            if (Database.get(order) == currentUser) {
                System.out.println(order.toString());
            }
        }

        System.out.println("1. Return");
        System.out.println("2. Delete order");

        int choice = InputService.intInput(2);
        if (choice == 0) {
            ordersPage("Write an appropriate input!");
            return;
        }
        switch (choice) {
            case 1:
                mainPage(" ");
                break;
            case 2:
                for (Order order : Database.keySet()) {
                    Database.deleteOrder(currentUser, order);
                }
                ordersPage("You deleted your orders");
                break;
            default:
                throw new InvalidChoiceException(choice);
        }
    }


}