package stream_api.tasks;

import lombok.NoArgsConstructor;
import stream_api.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor
public class Task3 {
    public static List<User> removeDuplicates(List<User> usersWithDuplicates) {
        return usersWithDuplicates.stream()
                .distinct()
                .collect(Collectors.toCollection(ArrayList::new));
    }
}