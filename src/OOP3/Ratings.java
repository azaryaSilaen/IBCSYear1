package OOP3;/*
Author: Azarya Silaen
 */

public class Ratings {
    private String name;
    private int rated;
    private String review;

    public Ratings(String name, int rated) {
        this.name = name;
        this.rated = rated;
        updateReview();
    }

    public void updateReview() {
        if (rated >= 3) {
            review = "proudly Recommended";
        }
        else {
            review = "Needs more rating";
        }
    }

    @Override
    public String toString() {
        return  name + ", " + review;
    }

    public void setRating(int newRate) {
        if (newRate <= 5 & newRate >= 1) {
            this.rated = newRate;
            updateReview();
        }
    }
}
