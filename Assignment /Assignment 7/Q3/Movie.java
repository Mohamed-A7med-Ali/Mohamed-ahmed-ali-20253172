
public class Movie {

    private String movieTitle;
    private String director;
    private double rating;

    public Movie() {
        movieTitle = "";
        director = "";
        rating = 0;
    }

    public Movie(String movieTitle, String director, double rating) {
        this.movieTitle = movieTitle;
        this.director = director;
        this.rating = rating;
    }

    public void updateRating(double newRating) {
        rating = newRating;
    }

    public boolean isRecommended() {
        return rating >= 7.5;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getDirector() {
        return director;
    }

    public double getRating() {
        return rating;
    }
}
