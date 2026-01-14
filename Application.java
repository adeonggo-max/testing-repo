public class Application {

    public static void main(String[] args) {
        UserRepository repository = new UserRepository();
        UserService service = new UserService(repository);

        User user = new User("1", "Budi", "budi@email.com");
        service.registerUser(user);

        User result = service.getUser("1");
        System.out.println(result.getName() + " - " + result.getEmail());
    }
}
