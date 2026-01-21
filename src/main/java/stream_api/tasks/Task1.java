package stream_api.tasks;

import lombok.NoArgsConstructor;
import stream_api.model.User;

import java.util.Comparator;
import java.util.List;

@NoArgsConstructor
public class Task1 {
    public static void run(List<User> users) {
        users.stream()
                .sorted(Comparator.comparing(User::getFirstName, String.CASE_INSENSITIVE_ORDER))
                .filter(user -> user.getAge() >= 25)
                .limit(3)
                .map(User::getFirstName)
                .forEach(System.out::println);
    }
}
