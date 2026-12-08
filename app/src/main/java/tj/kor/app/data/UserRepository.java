package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.User;

public class UserRepository {

    private static final List<User> users = new ArrayList<>();

    private UserRepository() {
    }

    public static void addUser(User user) {
        if (user == null || user.getId() == null) return;

        if (getUserById(user.getId()) == null) {
            users.add(user);
        }
    }

    public static List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    public static User getUserById(String id) {
        if (id == null) return null;

        for (User user : users) {
            if (id.equals(user.getId())) {
                return user;
            }
        }

        return null;
    }

    public static void updateUser(User updatedUser) {
        if (updatedUser == null || updatedUser.getId() == null) return;

        for (int i = 0; i < users.size(); i++) {
            if (updatedUser.getId().equals(users.get(i).getId())) {
                users.set(i, updatedUser);
                return;
            }
        }

        users.add(updatedUser);
    }

    public static void removeUser(String id) {
        if (id == null) return;

        for (int i = users.size() - 1; i >= 0; i--) {
            if (id.equals(users.get(i).getId())) {
                users.remove(i);
            }
        }
    }

    public static int getUserCount() {
        return users.size();
    }

    public static void clearUsers() {
        users.clear();
    }
}
