public class SimpleTest {
    // Test
    // Testing bot account
    // Issue 1: Hardcoded secret
    private String password = "admin123";
    
    // Issue 2: SQL injection
    public void login(String username) {
        String query = "SELECT * FROM users WHERE name = " + username;
        System.out.println(query);
    }
    
    // Issue 3: Missing null check
    public String greet(String name) {
        return "Hello, " + name.toUpperCase();
    }
}
