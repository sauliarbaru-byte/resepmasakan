package utils;

import model.User;

public class Session {

    private static User user;

    public static void setUser(
            User u) {

        user = u;
    }

    public static User getUser() {

        return user;
    }

    public static void clear() {

        user = null;
    }
}