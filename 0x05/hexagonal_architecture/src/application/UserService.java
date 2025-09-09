package application;

import domain.User;
import ports.UserRepository;
import java.util.List;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void createUser(String id, String name) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("id não pode ser vazio");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name não pode ser vazio");
        }
        userRepository.save(new User(id.trim(), name.trim()));
    }

    public User getUser(String id) {
        if (id == null) return null;
        return userRepository.findById(id);
    }

    public List<User> listUsers() {
        return userRepository.findAll();
    }
}
