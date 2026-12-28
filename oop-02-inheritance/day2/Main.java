package day2;

import java.util.Map;

public class Main {
    static void main() {
        GetRequest get = new GetRequest("/api/users", Map.of("Accept", "application/json"),Map.of("role","admin"));
        get.printBaseDetails();

        // Polymorphism test(Parent reference -> Child object)
        HttpRequest post = new PostRequest("/api/users",Map.of("Content-Type", "application/json"), "{\"name\": \"John\"}");
        post.printBaseDetails();
    }
}
