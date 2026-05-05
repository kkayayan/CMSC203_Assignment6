
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AcrobaticTest {

    private Acrobatic acrobat;

    @BeforeEach
    public void setUp() {
        acrobat = new Acrobatic("Lina", 22, 4, "Acrobat", "images/acrobat.png");
    }

    @Test
    public void testGetName() {
        assertEquals("Lina", acrobat.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(22, acrobat.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(4, acrobat.getYearsWorked());
    }

    @Test
    public void testGetJob() {
        assertEquals("Acrobat", acrobat.getJob());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/acrobat.png", acrobat.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Acrobatic - Name: Lina, Age: 22, Job: Acrobat, Years Worked: 4";
        assertEquals(expected, acrobat.toString());
    }
}
