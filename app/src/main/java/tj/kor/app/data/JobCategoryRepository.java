package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.JobCategory;

public class JobCategoryRepository {

    private static final List<JobCategory> categories =
            new ArrayList<>();

    private JobCategoryRepository() {
    }

    public static void addCategory(JobCategory category) {
        if (category == null) return;

        if (category.getId() != null &&
                getCategoryById(category.getId()) != null) {
            return;
        }

        categories.add(category);
    }

    public static List<JobCategory> getAllCategories() {
        return new ArrayList<>(categories);
    }

    public static JobCategory getCategoryById(String id) {
        if (id == null) return null;

        for (JobCategory category : categories) {
            if (id.equals(category.getId())) {
                return category;
            }
        }

        return null;
    }

    public static void removeCategory(String id) {
        if (id == null) return;

        for (int i = categories.size() - 1; i >= 0; i--) {
            if (id.equals(categories.get(i).getId())) {
                categories.remove(i);
            }
        }
    }

    public static int getCategoryCount() {
        return categories.size();
    }

    public static void clearCategories() {
        categories.clear();
    }
}
