package services;

import entity.User;

public interface UserService {
    Boolean registerUserId(User user);
    User getUserById(String userId);
}
