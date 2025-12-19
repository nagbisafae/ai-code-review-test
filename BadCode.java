public class BadCode {
    // Hardcoded secret - security issue!
    private String apiKey = "sk-1234567890abcdef";
    private String password = "admin123";
    
    // SQL Injection vulnerability
    public void getUserData(String userId) {
        String sql = "SELECT * FROM users WHERE id = " + userId;
        System.out.println(sql);
    }
    
    // Method too long (bad practice)
    public void veryLongMethod() {
        System.out.println("Line 1");
        System.out.println("Line 2");
        System.out.println("Line 3");
        System.out.println("Line 4");
        System.out.println("Line 5");
        System.out.println("Line 6");
        System.out.println("Line 7");
        System.out.println("Line 8");
        System.out.println("Line 9");
        System.out.println("Line 10");
        System.out.println("Line 11");
        System.out.println("Line 12");
        System.out.println("Line 13");
        System.out.println("Line 14");
        System.out.println("Line 15");
        System.out.println("Line 16");
        System.out.println("Line 17");
        System.out.println("Line 18");
        System.out.println("Line 19");
        System.out.println("Line 20");
        System.out.println("Line 21");
        System.out.println("Line 22");
        System.out.println("Line 23");
        System.out.println("Line 24");
        System.out.println("Line 25");
    }
    
    // No error handling
    public void riskyOperation() {
        int result = 10 / 0; // Will crash!
    }
    
    // Public field (bad encapsulation)
    public String sensitiveData;

     // New bad code - missing null checks
    public String processUser(String name) {
        return name.toUpperCase(); // Will crash if name is null!
    }
    
    // Another issue - hardcoded path
    public void saveToFile(String data) {
        String path = "C:\\hardcoded\\path\\data.txt";
        System.out.println("Saving to: " + path);
    }
    
    // Thread safety issue
    public static int counter = 0; // Not thread-safe!
    
    public void incrementCounter() {
        counter++; // Race condition!
    }
}
