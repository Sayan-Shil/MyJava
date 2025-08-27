package JavaCore.LamdaExpression.MethodReference.ConstructorReference;

import java.util.Scanner;

interface supplier<T> {
    T supply();
}

// Shared scanner — DON'T close it inside constructors
class InputHelper {
    public static final Scanner sc = new Scanner(System.in);
}

class Book {
    String Name;
    int page;
    String Author;
    double price;

    Book() {
        System.out.println("Enter Book Name:");
        Name = InputHelper.sc.nextLine();

        System.out.println("Enter Book Page:");
        page = InputHelper.sc.nextInt();
        InputHelper.sc.nextLine(); // consume leftover newline

        System.out.println("Enter Book Author:");
        Author = InputHelper.sc.nextLine();

        System.out.println("Enter Book Price:");
        price = InputHelper.sc.nextDouble();
        InputHelper.sc.nextLine(); // optional if no nextLine after this
    }

    public void getBookInfo() {
        System.out.println(Name + "     By " + Author + "\n...........................");
        System.out.println("Page No. : " + page);
        System.out.println("Price    : " + price);
    }
}

class Movie {
    String title;
    String director;
    int duration;
    double rating;

    Movie() {
        System.out.println("Enter Movie Title:");
        title = InputHelper.sc.nextLine();

        System.out.println("Enter Director:");
        director = InputHelper.sc.nextLine();

        System.out.println("Enter Duration (in minutes):");
        duration = InputHelper.sc.nextInt();

        System.out.println("Enter Rating:");
        rating = InputHelper.sc.nextDouble();
        InputHelper.sc.nextLine(); // consume newline
    }

    public void getMovieInfo() {
        System.out.println(title + "     Directed by " + director + "\n...........................");
        System.out.println("Duration : " + duration + " minutes");
        System.out.println("Rating   : " + rating + "/10");
    }
}

class Song {
    String title;
    String artist;
    String genre;
    double duration;

    Song() {
        System.out.println("Enter Song Title:");
        title = InputHelper.sc.nextLine();

        System.out.println("Enter Artist:");
        artist = InputHelper.sc.nextLine();

        System.out.println("Enter Genre:");
        genre = InputHelper.sc.nextLine();

        System.out.println("Enter Duration (in minutes):");
        duration = InputHelper.sc.nextDouble();
        InputHelper.sc.nextLine(); // consume newline
    }

    public void getSongInfo() {
        System.out.println(title + "     By " + artist + "\n...........................");
        System.out.println("Genre    : " + genre);
        System.out.println("Duration : " + duration + " minutes");
    }
}

public class GetObject {
    public static void main(String[] args) {
        supplier<Book> book = Book::new;
        supplier<Movie> movie = Movie::new;
        supplier<Song> song = Song::new;

        book.supply().getBookInfo();
        movie.supply().getMovieInfo();
        song.supply().getSongInfo();

        // close at the end ONLY
        InputHelper.sc.close();
    }
}
