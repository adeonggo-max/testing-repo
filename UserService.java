public class UserService {

    private UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public void registerUser(User user) {
        UserValidator.validate(user);
        repository.save(user);
    }

    public User getUser(String id) {
        return repository.findById(id);
    }
}