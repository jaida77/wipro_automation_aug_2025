package com.example;
import java.util.*;
import java.util.stream.Collectors;

// Searchable interface
interface Searchable {
    boolean searchByKeyword(String keyword);
}

// Abstract class MediaItem implements Searchable
abstract class MediaItem implements Searchable {
    private String title;
    private String releaseDate;
    private double rating;

    public MediaItem(String title, String releaseDate, double rating) {
        this.title = title;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }
    public String getReleaseDate() {
        return releaseDate;
    }
    public double getRating() {
        return rating;
    }
}

// Movie class extends MediaItem
class Movie extends MediaItem {
    private String director;
    private List<String> cast;
    private int duration;

    public Movie(String title, String releaseDate, double rating, String director, List<String> cast, int duration) {
        super(title, releaseDate, rating);
        this.director = director;
        this.cast = new ArrayList<>(cast);
        this.duration = duration;
    }

    public String getDirector() {
        return director;
    }

    public List<String> getCast() {
        return cast;
    }

    public int getDuration() {
        return duration;
    }

    // searchByKeyword implementation (case-insensitive)
    @Override
    public boolean searchByKeyword(String keyword) {
        String lowerKeyword = keyword.toLowerCase();

        if (getTitle().toLowerCase().contains(lowerKeyword)) return true;
        if (director.toLowerCase().contains(lowerKeyword)) return true;

        // Check cast members
        for (String member : cast) {
            if (member.toLowerCase().contains(lowerKeyword)) return true;
        }
        return false;
    }
}

public class Main {

    // Sorting method
    public static void sortByAttribute(List<Movie> movieList, String attribute, String order) {
        Comparator<Movie> comparator;

        switch (attribute.toLowerCase()) {
            case "title":
                comparator = Comparator.comparing(m -> m.getTitle().toLowerCase());
                break;
            case "releasedate":
                comparator = Comparator.comparing(Movie::getReleaseDate);
                break;
            case "director":
                comparator = Comparator.comparing(m -> m.getDirector().toLowerCase());
                break;
            case "duration":
                comparator = Comparator.comparingInt(Movie::getDuration);
                break;
            default:
                // If invalid attribute, do not sort
                return;
        }

        if (order.equalsIgnoreCase("desc")) {
            comparator = comparator.reversed();
        }

        Collections.sort(movieList, comparator);
    }

    // Non-editable main
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfMovies = Integer.parseInt(scanner.nextLine().trim());
        List<Movie> movieList = new ArrayList<>();

        for (int i = 0; i < numberOfMovies; i++) {
            String title = scanner.nextLine().trim();
            String releaseDate = scanner.nextLine().trim();
            double rating = Double.parseDouble(scanner.nextLine().trim());
            String director = scanner.nextLine().trim();
            int duration = Integer.parseInt(scanner.nextLine().trim());
            List<String> cast = Arrays.stream(scanner.nextLine().split(","))
                                      .map(String::trim)
                                      .collect(Collectors.toList());

            movieList.add(new Movie(title, releaseDate, rating, director, cast, duration));
        }

        String sortAttribute = scanner.nextLine().trim();
        String sortOrder = scanner.nextLine().trim();
        String searchKeyword = scanner.nextLine().trim();

        // Print movies matching the keyword
        movieList.stream()
                 .filter(movie -> movie.searchByKeyword(searchKeyword))
                 .forEach(movie -> System.out.println(movie.getTitle()));

        // Sort the movie list
        sortByAttribute(movieList, sortAttribute, sortOrder);

        // Print all movies sorted
        movieList.forEach(movie -> System.out.println(movie.getTitle()));

        scanner.close();
    }
}