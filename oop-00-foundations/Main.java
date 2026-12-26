public class Main{
    public static void main(String[] args) {
        // Test 1: Using the 2-argument shortcut constructor ( defaults to 200 )
        MockRoute route1 = new MockRoute("/api/login" , "POST");
        route1.printDetails();

        // Test 2: Using the 3-argument ( full )
        MockRoute route2 = new MockRoute("/api/secret" , "GET" , 403);
        route2.printDetails();

        //Test 3: Shared heap memory reference (no new keyword used!)
        MockRoute route3 = route1;
        route3.statusCode = 500; // Modifying route 3 also changes Route 1

        System.out.println("\nAfter changing route3.statusCode to 500 :");
        System.out.print("route1 is now -> ");
        route1.printDetails();

        // Test 4: testing 'finals' (Uncomment the line below to see compile error)
        // route1.version = "v2";
    }
}