import java.util.*;

public class App {
    public String getGreeting() {
        return "Hello, CI/CD World!";
    }

    public static void main(String[] args) {
        System.out.println(new App().getGreeting());
    }
}