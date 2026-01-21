package stream_api.tasks;

import lombok.NoArgsConstructor;
import stream_api.model.User;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@NoArgsConstructor
public class Task2 {
    public static void run(List<User> users){
        boolean hasUnder18 = users.stream().anyMatch(user -> user.getAge() < 18);
        System.out.println("Is there at least one user under 18: " + hasUnder18);

        boolean allNamesLongerThan1 = users.stream().allMatch(user -> user.getFirstName().length() > 1);
        System.out.println("All usernames are longer than 1 character: " + allNamesLongerThan1);

        boolean noneOlderThan80 = users.stream().noneMatch(user -> user.getAge() > 80);
        System.out.println("Are there any users over 80: " + noneOlderThan80);

        Optional<User> youngestUser  = users.stream().min(Comparator.comparing(User::getAge));
        youngestUser.ifPresent(user ->
                System.out.println("The youngest user is: " + user.getFirstName() + ", age " + user.getAge()));

        Optional<User> oldestUser = users.stream().max(Comparator.comparing(User::getAge));
        oldestUser.ifPresent(user ->
                System.out.println("The oldest user is: " + user.getFirstName() + ", age " + user.getAge()));

        long countAge18 = users.stream()
                .filter(user -> user.getAge() == 18)
                .count();

        System.out.println("How many users are 18 years old: " + countAge18);

        Map<Boolean, List<User>> partitionedByAdult = users.stream()
                .collect(Collectors.partitioningBy(user -> user.getAge() < 18));
        List<User> minors = partitionedByAdult.get(true);
        List<User> adults = partitionedByAdult.get(false);

        System.out.println("Minors: " + minors);
        System.out.println("Adults: " + adults);
    }
}
