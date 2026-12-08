package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.SavedSearch;

public class SavedSearchRepository {

    private static final List<SavedSearch> searches =
            new ArrayList<>();

    private SavedSearchRepository() {
    }

    public static void addSearch(SavedSearch search) {
        if (search == null) return;

        if (search.getId() != null &&
                getSearchById(search.getId()) != null) {
            return;
        }

        searches.add(search);
    }

    public static List<SavedSearch> getAllSearches() {
        return new ArrayList<>(searches);
    }

    public static List<SavedSearch> getUserSearches(String userId) {
        List<SavedSearch> result = new ArrayList<>();

        if (userId == null) return result;

        for (SavedSearch search : searches) {
            if (userId.equals(search.getUserId())) {
                result.add(search);
            }
        }

        return result;
    }

    public static SavedSearch getSearchById(String id) {
        if (id == null) return null;

        for (SavedSearch search : searches) {
            if (id.equals(search.getId())) {
                return search;
            }
        }

        return null;
    }

    public static void removeSearch(String id) {
        if (id == null) return;

        for (int i = searches.size() - 1; i >= 0; i--) {
            if (id.equals(searches.get(i).getId())) {
                searches.remove(i);
            }
        }
    }

    public static int getSearchCount() {
        return searches.size();
    }

    public static void clearSearches() {
        searches.clear();
    }
}
