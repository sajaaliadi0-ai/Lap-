import java.util.ArrayList;
import java.util.List;

public class User implements Observer {

    private String name;
    private List<String> favoriteGenres;

    public User(String name) {
        this.name = name;
        favoriteGenres = new ArrayList<>();
    }

    public void addFavoriteGenre(String genre) {
        if (!favoriteGenres.contains(genre)) {
            favoriteGenres.add(genre);
        }
    }

    public void removeFavoriteGenre(String genre) {
        favoriteGenres.remove(genre);
    }

    public boolean likesGenre(String genre) {
        return favoriteGenres.contains(genre);
    }

    @Override
    public void update(Movie movie) {

        if (likesGenre(movie.getGenre())) {

            System.out.println(
                "Notification for " + name +
                ": New movie " + movie.getName() +
                " uploaded in " + movie.getGenre() + " genre."
            );
        }
    }
}
