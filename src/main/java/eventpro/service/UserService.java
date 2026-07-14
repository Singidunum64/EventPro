package eventpro.service;

import eventpro.model.User;
import eventpro.storage.AppStorage;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final AppStorage storage;

    public UserService(AppStorage storage) {
        this.storage = storage;
    }

    public List<User> getAllUsers() {
        return storage.getUsers();
    }

    public void addUser(User user) {

        Long nextId = storage.getUsers()
                .stream()
                .mapToLong(User::getId)
                .max()
                .orElse(0);

        user.setId(nextId + 1);

        storage.getUsers().add(user);
    }

    public User login(String email, String password) {

        return storage.getUsers()
                .stream()
                .filter(user ->
                        user.getEmail().equalsIgnoreCase(email)
                                && user.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }

    public User getUserById(Long id) {

        return storage.getUsers()
                .stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public boolean emailExists(String email) {

        return storage.getUsers()
                .stream()
                .anyMatch(user ->
                        user.getEmail().equalsIgnoreCase(email));
    }

}