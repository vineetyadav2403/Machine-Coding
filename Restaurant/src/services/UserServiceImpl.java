package services;

import entity.User;
import repository.UserRepository;

public class UserServiceImpl implements UserService {

    public UserServiceImpl() {
    }

    @Override
    public Boolean registerUserId(User user) {
        return UserRepository.getInstance().registerUser(user);
    }

    @Override
    public User getUserById(String userId) {
        return UserRepository.getInstance().getUserById(userId);
    }
}
