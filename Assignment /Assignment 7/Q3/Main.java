
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of movies: ");
        int n = input.nextInt();
        input.nextLine();

        Movie[] movies = new Movie[n];

        for (int i = 0; i < n; i++) {

            System.out.println("Movie " + (i + 1));

            System.out.print("Enter movie title: ");
            String title = input.nextLine();

            System.out.print("Enter director: ");
            String director = input.nextLine();

            System.out.print("Enter rating: ");
            double rating = input.nextDouble();
            input.nextLine();

            movies[i] = new Movie(title, director, rating);
        }

        System.out.print("Enter movie number to update rating: ");
        int index = input.nextInt();

        System.out.print("Enter new rating: ");
        double newRating = input.nextDouble();

        movies[index - 1].updateRating(newRating);

        for (int i = 0; i < n; i++) {

            System.out.println("\nMovie " + (i + 1));
            System.out.println("Title: " + movies[i].getMovieTitle());
            System.out.println("Director: " + movies[i].getDirector());
            System.out.println("Rating: " + movies[i].getRating());
            System.out.println("Recommended: " + movies[i].isRecommended());
        }
    }
}
