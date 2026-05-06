package deliveryapp.models;

public class Review {
    private User user;
    public int rating;
    private String comment;

    public Review(User user, int rating, String comment) {
        this.user = user;
        this.rating = rating;
        this.comment = comment;
    }
}
