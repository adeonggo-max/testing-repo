import java.util.HashMap;
import java.util.Map;

public class UserRepository {

    private Map<String, User> database = new HashMap<>();

    public void save(User user) {
        database.put(user.getId(), user);
    }

    public User findById(String id) {
        return database.get(id);
    }
}
