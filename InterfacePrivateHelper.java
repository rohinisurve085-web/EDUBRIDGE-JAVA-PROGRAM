interface GreetingService {
    private void printGreeting() {
        System.out.println("Welcome to the learning program!");
    }

    default void greet() {
        printGreeting();
    }
}

public class InterfacePrivateHelper {
    public static void main(String[] args) {
        GreetingService service = new GreetingService() {};
        service.greet();
    }
}
