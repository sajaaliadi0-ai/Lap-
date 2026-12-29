import java.util.ArrayList;
import java.util.List;

public class NotificationService implements Subject {

    private List<Observer> users;

    public NotificationService() {
        users = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer observer) {
        users.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        users.remove(observer);
    }

    @Override
    public void notifyObservers(Movie movie) {

        for (Observer user : users) {
            user.update(movie);
        }
    }

    public void uploadMovie(Movie movie) {

        System.out.println(
            "\nNew movie uploaded: " + movie.getName()
        );

        notifyObservers(movie);
    }
}
