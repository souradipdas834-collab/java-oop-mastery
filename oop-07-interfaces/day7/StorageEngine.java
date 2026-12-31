package day7;
// Saving or updating data: void/boolean
// Fetching data: return the exact type of data stored
// Checking condition(method starts with has, is, can, contain): boolean
// Deleting data: void/boolean

public interface StorageEngine {
    void saveRoute( String path, String jsonResponse);
    String getResponse(String path);
    boolean routeExist(String path);
    void deleteRoute(String path);

}
