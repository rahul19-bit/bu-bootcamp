import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class ContactTest {
    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact("Ada Lovelace", "+1 617 555 0101");
    }

    @Test
    void testGetName() {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void testGetPhone() {
        assertEquals("+1 617 555 0101", contact.getPhone());
    }

    @Test
    void testToStringContainsName() {
        assertTrue(contact.toString().contains("Ada Lovelace"));
    }

    @Test
    void testToStringContainsPhone() {
        assertTrue(contact.toString().contains("+1 617 555 0101"));
    }

    @Test
    void testToStringFormat() {
        assertEquals("Ada Lovelace | +1 617 555 0101", contact.toString());

    }
    @Test
    void testDifferentContactsHaveDifferentPhones() {
        Contact alan = new Contact("Alan Turing", "+1 617 555 0202");

        assertNotEquals(contact.getPhone(), alan.getPhone());
    }
}
