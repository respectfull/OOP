package repository;

import domain.User;

import java.util.HashMap;

public interface UserStorage {
    static HashMap<String, User> users = new HashMap<>();

    static HashMap<Integer, User> getUsers() {
        return null;
    }
}
