
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Arena("Red", 50.0, 30.0, "images/arena.png");
    }

    @Test
    public void testInitialValues() {
        assertEquals("Red", arena.getColor());
        assertEquals(50.0, arena.getLength());
        assertEquals(30.0, arena.getWidth());
        assertEquals("Arena", arena.getBuildingType());
        assertEquals("images/arena.png", arena.getImagePath());
    }

    @Test
    public void testSetColor() {
        arena.setColor("Blue");
        assertEquals("Blue", arena.getColor());
    }

    @Test
    public void testSetSize() {
        arena.setSize(100.0, 75.0);
        assertEquals(100.0, arena.getLength());
        assertEquals(75.0, arena.getWidth());
    }

    @Test
    public void testSetBuildingType() {
        arena.setBuildingType("Mega Arena");
        assertEquals("Mega Arena", arena.getBuildingType());
    }

    @Test
    public void testToString() {
        String expected = String.format(
            "\nBuilding Type: %s \nColor: %s \nSize: %.1f x %.1f\n",
            "Arena", "Red", 50.0, 30.0
        );

        assertEquals(expected, arena.toString());
    }
}
