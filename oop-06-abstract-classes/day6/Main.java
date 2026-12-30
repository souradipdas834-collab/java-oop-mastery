package day6;
import java.util.List;
import java.util.ArrayList;

public class Main {
    static void main() {
        List<String> ApiRoute = List.of(new String[]{"/api/users", "/api/orders", "/api/auth"});
        // Dynamic Method Dispatch( Parent ref -> Child obj(); )
        BaseExporter jsonexpoter = new JsonExporter("routes.json");
        BaseExporter csvexpoter = new CsvExporter("routes.csv");
        jsonexpoter.export(ApiRoute);
        csvexpoter.export(ApiRoute);

        // Test for empty list
        jsonexpoter.export(List.of());
    }
}
