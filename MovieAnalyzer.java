
import java.util.*;

class Movie {
    String title;
    String genre;
    double rating;
    int year;

    Movie(String title, String genre, double rating, int year) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.year = year;
    }

    public String toString() {
        return String.format("%-20s %-12s %-8.1f %d",
                title, genre, rating, year);
    }
}

public class MovieAnalyzer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Movie> movies = new ArrayList<>();

        movies.add(new Movie("Inception", "Sci-Fi", 9.0, 2010));
        movies.add(new Movie("Interstellar", "Sci-Fi", 9.2, 2014));
        movies.add(new Movie("Titanic", "Romance", 8.5, 1997));
        movies.add(new Movie("The Notebook", "Romance", 8.0, 2004));
        movies.add(new Movie("Avengers", "Action", 8.8, 2019));

        int choice;

        do {
            System.out.println("\n--- MOVIE ANALYZER ---");
            System.out.println("1. Display All Movies");
            System.out.println("2. Sort by Rating");
            System.out.println("3. Sort by Year");
            System.out.println("4. Filter by Genre");
            System.out.println("5. Highest Rated in Each Genre");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    movies.forEach(System.out::println);
                    break;

                case 2:
                    movies.sort(
                        Comparator.comparingDouble(
                            (Movie m) -> m.rating
                        ).reversed()
                    );

                    System.out.println("\nSorted by Rating:");
                    movies.forEach(System.out::println);
                    break;

                case 3:
                    movies.sort(
                        Comparator.comparingInt(m -> m.year)
                    );

                    System.out.println("\nSorted by Year:");
                    movies.forEach(System.out::println);
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Enter Genre: ");
                    String genre = sc.nextLine();

                    movies.stream()
                        .filter(m -> m.genre.equalsIgnoreCase(genre))
                        .forEach(System.out::println);
                    break;

                case 5:
                    Map<String, Movie> bestMovies = new HashMap<>();

                    for (Movie m : movies) {
                        if (!bestMovies.containsKey(m.genre) ||
                            m.rating > bestMovies.get(m.genre).rating) {

                            bestMovies.put(m.genre, m);
                        }
                    }

                    System.out.println("\nHighest Rated Movies:");

                    bestMovies.forEach((g, m) -> {
                        System.out.println(g + ": " + m.title +
                                           " (" + m.rating + ")");
                    });
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}

