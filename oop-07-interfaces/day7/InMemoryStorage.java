package day7;

import java.util.HashMap;
import java.util.Map;

public class InMemoryStorage implements StorageEngine{
    private final Map<String, String> database = new HashMap<>();

    @Override
    public void saveRoute(String path, String jsonResponse) {
        database.put(path,jsonResponse);
        System.out.println("Saved route: " +path);
    }

    @Override
    public String getResponse(String path) {
        String pathValue = database.get(path);
        // Stored inside String literal so no need to call 'database.get(path)' twice
        if(pathValue == null) return "ERROR: 404 NOT FOUND";
        else return pathValue;
    }

    @Override
    public boolean routeExist(String path) {
        return database.containsKey(path);
    }

    @Override
    public void deleteRoute(String path) {
        if(routeExist(path)) {
            database.remove(path);
            System.out.println(path + " deleted");
        }
        else System.out.println("ERROR: 404 NOT FOUND");
    }
}
