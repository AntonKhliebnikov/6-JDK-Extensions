package stream_api.data;

import lombok.NoArgsConstructor;
import stream_api.model.Gender;
import stream_api.model.User;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
public class UserDataFactory {
    public static List<User> createUsers() {
        List<User> users = new ArrayList<>();
        users.add(new User("Anton", "Khliebnikov", 26, Gender.MALE));
        users.add(new User("Kostya", "Nadkyrnychnyi", 39, Gender.MALE));
        users.add(new User("Max", "Zvarych", 85, Gender.MALE));
        users.add(new User("Pavel", "Stolyarov", 41, Gender.MALE));
        users.add(new User("Polyna", "Barduk", 24, Gender.FEMALE));
        users.add(new User("Kris", "Vovchanska", 29, Gender.FEMALE));
        users.add(new User("Maria", "Maluga", 18, Gender.FEMALE));
        users.add(new User("Liuda", "Dereviaha", 18, Gender.MALE));
        users.add(new User("Sasha", "Dzerich", 32, Gender.FEMALE));
        users.add(new User("Iryna", "Khrustralova", 17, Gender.MALE));

        return users;
    }

    public static List<User> createUsersWithDuplicates() {
        List<User> users = new ArrayList<>();
        users.add(new User("Anton", "Khliebnikov", 26, Gender.MALE));
        users.add(new User("Anton", "Khliebnikov", 26, Gender.MALE));
        users.add(new User("Kris", "Vovchanska", 29, Gender.FEMALE));

        return users;
    }
}
