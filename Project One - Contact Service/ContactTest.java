/*
 * ContactTest.java
 * Author: Draven Chen
 * Course: CS 320 - Software Test, Automation, and QA
 * Module Three Milestone - Contact Service
 *
 * JUnit 5 tests verifying every Contact class requirement:
 *  1. Contact ID: required, unique, max 10 chars, not null, not updatable
 *  2. firstName: required, max 10 chars, not null
 *  3. lastName:  required, max 10 chars, not null
 *  4. phone:     required, exactly 10 digits, not null
 *  5. address:   required, max 30 chars, not null
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;

public class ContactTest {

    private Contact validContact() {
        return new Contact("1234567890", "Draven", "Chen", "0812345678", "123 Main Street");
    }

    // ---------- Valid construction ----------

    @Test
    public void testContactCreatedWithValidValues() {
        Contact contact = validContact();
        assertEquals("1234567890", contact.getContactId());
        assertEquals("Draven", contact.getFirstName());
        assertEquals("Chen", contact.getLastName());
        assertEquals("0812345678", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    public void testContactAcceptsValuesAtMaximumLength() {
        Contact contact = new Contact("ABCDEFGHIJ", "Abcdefghij", "Klmnopqrst",
                "9999999999", "123456789012345678901234567890");
        assertEquals(10, contact.getContactId().length());
        assertEquals(10, contact.getFirstName().length());
        assertEquals(10, contact.getLastName().length());
        assertEquals(30, contact.getAddress().length());
    }

    // ---------- Requirement 1: Contact ID ----------

    @Test
    public void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345678901", "Draven", "Chen", "0812345678", "123 Main Street"));
    }

    @Test
    public void testContactIdNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(null, "Draven", "Chen", "0812345678", "123 Main Street"));
    }

    @Test
    public void testContactIdNotUpdatable() {
        // Contact must not expose any way to change the ID after creation.
        for (Method method : Contact.class.getMethods()) {
            assertEquals(false, method.getName().equals("setContactId"),
                    "Contact should not have a setContactId method");
        }
        Contact contact = validContact();
        contact.setFirstName("Other");
        assertEquals("1234567890", contact.getContactId());
    }

    // ---------- Requirement 2: firstName ----------

    @Test
    public void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("1", "Abcdefghijk", "Chen", "0812345678", "123 Main Street"));
    }

    @Test
    public void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("1", null, "Chen", "0812345678", "123 Main Street"));
    }

    @Test
    public void testSetFirstNameValidAndInvalid() {
        Contact contact = validContact();
        contact.setFirstName("Ravey");
        assertEquals("Ravey", contact.getFirstName());
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("Abcdefghijk"));
        assertEquals("Ravey", contact.getFirstName()); // unchanged after rejected updates
    }

    // ---------- Requirement 3: lastName ----------

    @Test
    public void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("1", "Draven", "Abcdefghijk", "0812345678", "123 Main Street"));
    }

    @Test
    public void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("1", "Draven", null, "0812345678", "123 Main Street"));
    }

    @Test
    public void testSetLastNameValidAndInvalid() {
        Contact contact = validContact();
        contact.setLastName("Sun");
        assertEquals("Sun", contact.getLastName());
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("Abcdefghijk"));
        assertEquals("Sun", contact.getLastName());
    }

    // ---------- Requirement 4: phone ----------

    @Test
    public void testPhoneTooShort() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("1", "Draven", "Chen", "081234567", "123 Main Street"));
    }

    @Test
    public void testPhoneTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("1", "Draven", "Chen", "08123456789", "123 Main Street"));
    }

    @Test
    public void testPhoneNotAllDigits() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("1", "Draven", "Chen", "081234567a", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("1", "Draven", "Chen", "081-234-56", "123 Main Street"));
    }

    @Test
    public void testPhoneNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("1", "Draven", "Chen", null, "123 Main Street"));
    }

    @Test
    public void testSetPhoneValidAndInvalid() {
        Contact contact = validContact();
        contact.setPhone("1112223333");
        assertEquals("1112223333", contact.getPhone());
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("abcdefghij"));
        assertEquals("1112223333", contact.getPhone());
    }

    // ---------- Requirement 5: address ----------

    @Test
    public void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("1", "Draven", "Chen", "0812345678", "1234567890123456789012345678901"));
    }

    @Test
    public void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("1", "Draven", "Chen", "0812345678", null));
    }

    @Test
    public void testSetAddressValidAndInvalid() {
        Contact contact = validContact();
        contact.setAddress("Bogor, West Java");
        assertEquals("Bogor, West Java", contact.getAddress());
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class, () ->
                contact.setAddress("1234567890123456789012345678901"));
        assertEquals("Bogor, West Java", contact.getAddress());
    }
}
