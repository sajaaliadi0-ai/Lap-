public class MovieFlix {

    public static void main(String[] args) {

        NotificationService service =
                new NotificationService();

        User ahmad = new User("Ahmad");
        User sara = new User("Sara");
        User noor = new User("Noor");

        ahmad.addFavoriteGenre("Horror");
        ahmad.addFavoriteGenre("Thriller");

        sara.addFavoriteGenre("Comedy");

        noor.addFavoriteGenre("Horror");

        service.registerObserver(ahmad);
        service.registerObserver(sara);
        service.registerObserver(noor);

        Movie movie1 = new Movie("The Nun", "Horror");

        service.uploadMovie(movie1);

        Movie movie2 = new Movie("Funny Movie", "Comedy");

        service.uploadMovie(movie2);

        ahmad.removeFavoriteGenre("Horror");

        Movie movie3 = new Movie("New Horror Movie", "Horror");

        service.uploadMovie(movie3);
    }
}
