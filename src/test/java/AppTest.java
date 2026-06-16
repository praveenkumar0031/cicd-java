

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {
    
    @Test
    public void testGreeting() {
        App app = new App();
        
        // Verifies if the returned string matches our expectation
        assertEquals("Hello, CI/CD World!", app.getGreeting());
    }
}