package stream_api;

import stream_api.data.UserDataFactory;
import stream_api.model.User;
import stream_api.tasks.Task1;
import stream_api.tasks.Task2;
import stream_api.tasks.Task4;

import java.util.List;

public class Main {
    public static void main(String[] args) {
//        List<User> users = UserDataFactory.createUsersWithDuplicates();
//        System.out.println(Task3.removeDuplicates(users));
        Task4.run();
    }
}
