package app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.List;

// this class recieves requests from UserController.java and utilizes the methods declared in UserRepository

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public Optional<User> findByID (long id) {
        return userRepository.findById(id);
    }
    public List<User> findByName (String name) {
        return userRepository.findByName(name);
    }
    public List<User> findAll() {
        return userRepository.findAll();
    }
}
