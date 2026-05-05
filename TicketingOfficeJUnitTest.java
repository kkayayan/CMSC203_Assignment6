/*
 * Class: CMSC203 
 * Instructor: Grigoriy Grinberg
 * Description: TicketingOffice JUNIT test class
 * Due: 05/04/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Khachatur Kayayan
*/
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
    public void setUp() {
        office = new TicketingOffice("White", 20.0, 15.0, "images/ticket.png");
    }

    @Test
    public void testInitialValues() {
        assertEquals("White", office.getColor());
        assertEquals(20.0, office.getLength());
        assertEquals(15.0, office.getWidth());
        assertEquals("Ticketing Office", office.getBuildingType());
        assertEquals("images/ticket.png", office.getImagePath());
    }

    @Test
    public void testSetColor() {
        office.setColor("Green");
        assertEquals("Green", office.getColor());
    }

    @Test
    public void testSetSize() {
        office.setSize(40.0, 25.0);
        assertEquals(40.0, office.getLength());
        assertEquals(25.0, office.getWidth());
    }

    @Test
    public void testSetBuildingType() {
        office.setBuildingType("Main Ticket Office");
        assertEquals("Main Ticket Office", office.getBuildingType());
    }

    @Test
    public void testToString() {
        String expected = String.format(
            "\nBuilding Type: %s \nColor: %s \nSize: %.1f x %.1f\n",
            "Ticketing Office", "White", 20.0, 15.0
        );

        assertEquals(expected, office.toString());
    }
}
