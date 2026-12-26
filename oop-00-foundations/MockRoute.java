public class MockRoute{
    // 1. Instance Variables (Fields)
    String path;
    String method;
    int statusCode;
    final String version= "v1";// Locked with final so that it cannot be changed later

    // 2. Constructor 1: Full Constructor ( Takes all 3 values )
    public MockRoute(String path, String method, int statusCode) {
        this.path = path;
        this.method = method;
        this.statusCode = statusCode;
    }

    // 2. Constructor 2: Overloaded shortcut Constructor ( defaults statusCode to 200 )
    public MockRoute(String path, String method) {
        //Calls Constructor 1 above using 'this(...)'
        this(path, method, 200);
    }

    //4. Method to display the route details
    public void printDetails() {
        System.out.println("[" + version + "] " + method + " " + path + "-> Status: " + statusCode);
    }
}
