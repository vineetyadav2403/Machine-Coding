package repository;

import entity.User;
import exception.InvalidUserException;
import exception.UserNotFoundException;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class UserRepository {
    private static volatile UserRepository instance;

    private UserRepository() {}

    public static UserRepository getInstance() {
        if (instance == null) {
            synchronized (UserRepository.class) {
                if (instance == null) {
                    instance = new UserRepository();
                }
            }
        }
        return instance;
    }

    private final Map<String, User> userMap = new HashMap<>();

    public User getUserById(String id) {
        if(userMap.containsKey(id)) return userMap.get(id);
        else throw new UserNotFoundException("User is not found for user id : " + id);
    }

    public synchronized Boolean registerUser(User user) {
        if(Objects.isNull(user))
            throw new InvalidUserException("User should not be null");
        if(userMap.containsKey(user.getUserId())) {
            throw new InvalidUserException("User is already exists in the system");
        }

        userMap.put(user.getUserId(), user);
        return true;
    }
}
