package service;

import java.util.Scanner;

public class InputService extends Checker {
    private static final Scanner scanner = new Scanner(System.in);

    public static String stringInput() {
        return scanner.nextLine();
    }

    public static Integer intInput(int numberOfChoices) {
        int t = intInput();
        if (t > numberOfChoices || t < 1) {
            return 0;
        }
        return t;
    }

    public static double doubleInput() {
        return scanner.nextDouble();
    }
}
