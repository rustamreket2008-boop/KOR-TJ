package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.Favorite;

public class FavoriteRepository {

    private static final List<Favorite> favorites = new ArrayList<>();

    private FavoriteRepository() {
    }

    public static void addFavorite(Favorite favorite) {
        if (favorite == null) return;

        for (Favorite item : favorites) {
            if (item.getId() != null &&
                    item.getId().equals(favorite.getId())) {
                return;
            }
        }

        favorites.add(favorite);
    }

    public static List<Favorite> getAllFavorites() {
        return new ArrayList<>(favorites);
    }

    public static void removeFavorite(String id) {
        if (id == null) return;

        for (int i = favorites.size() - 1; i >= 0; i--) {
            if (id.equals(favorites.get(i).getId())) {
                favorites.remove(i);
            }
        }
    }

    public static boolean isFavorite(String id) {
        if (id == null) return false;

        for (Favorite item : favorites) {
            if (id.equals(item.getId())) {
                return true;
            }
        }

        return false;
    }

    public static void clearFavorites() {
        favorites.clear();
    }

    public static int getFavoriteCount() {
        return favorites.size();
    }
}
