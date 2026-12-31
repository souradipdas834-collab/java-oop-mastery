package day7;
public class Main {
    // cannot make object of interfaces
    static void main() {
        // StorageEngine storage = new StorageEngine();

        StorageEngine storage = new InMemoryStorage();
        storage.saveRoute("/api/users","{\"id\": 1, \"name\": \"Riju\"}");
        storage.saveRoute("/api/auth","{\"id\": 2, \"name\": \"Bobby\"}");
        System.out.println(storage.getResponse("/api/users"));
        System.out.println(storage.getResponse("/api/auth"));
        System.out.println(storage.getResponse("/api/admin"));
        System.out.println(storage.routeExist("/api/users"));
        System.out.println(storage.routeExist("/api/admin"));
        storage.deleteRoute("/api/users");
        storage.deleteRoute("/api/users");
    }
}
