package tj.kor.app.data;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.Favorite;

public class FavoriteRepository {

    private static final FirebaseFirestore db =
            FirebaseFirestore.getInstance();

    private static final List<Favorite> favorites =
            new ArrayList<>();

    private FavoriteRepository() {
    }

    public interface ActionCallback {
        void onSuccess();
        void onError(Exception error);
    }

    public interface FavoritesCallback {
        void onSuccess(List<Favorite> favorites);
        void onError(Exception error);
    }

    // Илова ба Firebase
    public static void addFavoriteToCloud(
            Favorite favorite,
            ActionCallback callback
    ) {
        FirebaseUser user =
                FirebaseAuth.getInstance().getCurrentUser();

        if (user == null || favorite == null) {
            if (callback != null) {
                callback.onError(
                        new Exception("Аввал ба аккаунт ворид шавед")
                );
            }
            return;
        }

        String id = favorite.getId();

        if (id == null || id.trim().isEmpty()) {
            if (callback != null) {
                callback.onError(
                        new Exception("ID-и вакансия нодуруст аст")
                );
            }
            return;
        }

        favorite.setUserId(user.getUid());

        String documentId =
                Integer.toHexString(id.hashCode());

        db.collection("users")
                .document(user.getUid())
                .collection("favorites")
                .document(documentId)
                .set(favorite)
                .addOnSuccessListener(unused -> {
                    if (callback != null) {
                        callback.onSuccess();
                    }
                })
                .addOnFailureListener(error -> {
                    if (callback != null) {
                        callback.onError(error);
                    }
                });
    }

    // Гирифтани дӯстдоштаҳои корбари воридшуда
    public static void loadFavorites(
            FavoritesCallback callback
    ) {
        FirebaseUser user =
                FirebaseAuth.getInstance().getCurrentUser();

        if (user == null) {
            if (callback != null) {
                callback.onError(
                        new Exception("Аввал ба аккаунт ворид шавед")
                );
            }
            return;
        }

        db.collection("users")
                .document(user.getUid())
                .collection("favorites")
                .get()
                .addOnSuccessListener(snapshot -> {

                    List<Favorite> result = new ArrayList<>();

                    for (DocumentSnapshot document : snapshot) {
                        Favorite favorite =
                                document.toObject(Favorite.class);

                        if (favorite != null) {
                            favorite.setId(
                                    document.getString("id")
                            );
                            result.add(favorite);
                        }
                    }

                    if (callback != null) {
                        callback.onSuccess(result);
                    }
                })
                .addOnFailureListener(error -> {
                    if (callback != null) {
                        callback.onError(error);
                    }
                });
    }

    // Хориҷ аз Firebase
    public static void removeFavoriteFromCloud(
            String id,
            ActionCallback callback
    ) {
        FirebaseUser user =
                FirebaseAuth.getInstance().getCurrentUser();

        if (user == null || id == null || id.trim().isEmpty()) {
            if (callback != null) {
                callback.onError(
                        new Exception("Маълумот нодуруст аст")
                );
            }
            return;
        }

        String documentId =
                Integer.toHexString(id.hashCode());

        db.collection("users")
                .document(user.getUid())
                .collection("favorites")
                .document(documentId)
                .delete()
                .addOnSuccessListener(unused -> {
                    if (callback != null) {
                        callback.onSuccess();
                    }
                })
                .addOnFailureListener(error -> {
                    if (callback != null) {
                        callback.onError(error);
                    }
                });
    }

    // Методҳои кӯҳна — муваққатан барои мутобиқат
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
