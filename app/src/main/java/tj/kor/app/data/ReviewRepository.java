package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.Review;

public class ReviewRepository {

    private static final List<Review> reviews = new ArrayList<>();

    private ReviewRepository() {
    }

    public static void addReview(Review review) {
        if (review != null) {
            reviews.add(review);
        }
    }

    public static List<Review> getAllReviews() {
        return new ArrayList<>(reviews);
    }

    public static List<Review> getCompanyReviews(String companyId) {
        List<Review> result = new ArrayList<>();

        if (companyId == null) return result;

        for (Review review : reviews) {
            if (companyId.equals(review.getCompanyId())) {
                result.add(review);
            }
        }

        return result;
    }

    public static double getAverageRating(String companyId) {
        List<Review> companyReviews = getCompanyReviews(companyId);

        if (companyReviews.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Review review : companyReviews) {
            total += review.getRating();
        }

        return total / companyReviews.size();
    }

    public static void clearReviews() {
        reviews.clear();
    }

    public static int getReviewCount() {
        return reviews.size();
    }
}
