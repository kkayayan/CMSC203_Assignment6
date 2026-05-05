import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ClerkTest {

    private Clerk clerk;

    @BeforeEach
    public void setUp() {
        clerk = new Clerk("John", 28, 3, "Clerk", "images/clerk.png");
    }

    @Test
    public void testGetName() {
        assertEquals("John", clerk.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(28, clerk.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(3, clerk.getYearsWorked());
    }

    @Test
    public void testGetJob() {
        assertEquals("Clerk", clerk.getJob());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/clerk.png", clerk.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Clerk - Name: John, Age: 28, Job: Clerk, Years Worked: 3";
        assertEquals(expected, clerk.toString());
    }
}
