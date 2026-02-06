package service;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Checker {
    protected static Scanner scanner = new Scanner(System.in);

    public static boolean loginIsProper(String login) {
        if (login.length() < 4) {
            return false;
        }

        boolean capitalLetter = contains(login, 65, 91);
        boolean letter = contains(login, 97, 123);
        //boolean digit = contains(login, 48, 58);
        //boolean specialSymbol = contains(login, 21, 30);

        return capitalLetter && letter;
    }

    public static boolean passwordIsProper(String password) {
        if (password.length() < 8) {
            return false;
        }

        boolean capitalLetter = contains(password, 65, 91);
        boolean letter = contains(password, 97, 123);
        boolean digit = contains(password, 48, 58);
        //boolean specialSymbol = contains(password, 21, 30);

        return (letter || capitalLetter) && digit;
    }

    public static Integer intInput() {
        int t;
        try {
            t = scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return 0;
        }
        return t;
    }

    private static boolean contains(String str, int start, int end) {
        for (int i = start; i < end; i++) {
            for (char c : str.toCharArray()) {
                if (c == (char) i) {
                    return true;
                }
            }
        }
        return false;
    }
}
