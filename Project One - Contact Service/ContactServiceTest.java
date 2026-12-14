/*
 * ContactServiceTest.java
 * Author: Draven Chen
 * Course: CS 320 - Software Test, Automation, and QA
 * Module Three Milestone - Contact Service
 *
 * JUnit 5 tests verifying every ContactService requirement:
 *  1. Add contacts with a unique ID
 *  2. Delete contacts per contact ID
 *  3. Update firstName, lastName, phone number, and address per contact ID
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;

    @BeforeEach
    public void setUp() {
        service = new ContactService();
        service.addContact(new Contact("C001", "Draven", "Chen", "0812345678", "123 Main Street"));
    }

    // ---------- Requirement 1: Add with unique ID ----------

    @Test
    public void testAddContact() {
        Contact contact = new Contact("C002", "Ravey", "Sun", "1112223333", "456 Oak Avenue");
        service.addContact(contact);
        assertNotNull(service.getContact("C002"));
        assertEquals("Ravey", service.getContact("C002").getFirstName());
    }

    @Test
    public void testAddContactDuplicateIdFails() {
        Contact duplicate = new Contact("C001", "Other", "Person", "9998887777", "789 Pine Road");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
        // The original contact is untouched.
        assertEquals("Draven", service.getContact("C001").getFirstName());
    }

    @Test
    public void testAddNullContactFails() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    // ---------- Requirement 2: Delete per contact ID ----------

    @Test
    public void testDeleteContact() {
        service.deleteContact("C001");
        assertNull(service.getContact("C001"));
    }

    @Test
    public void testDeleteNonexistentContactFails() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("NOPE"));
    }

    @Test
    public void testDeletedIdCanBeReused() {
        service.deleteContact("C001");
        service.addContact(new Contact("C001", "New", "Owner", "5554443333", "1 New Street"));
        assertEquals("New", service.getContact("C001").getFirstName());
    }

    // ---------- Requirement 3: Update fields per contact ID ----------

    @Test
    public void testUpdateFirstName() {
        service.updateFirstName("C001", "Ravey");
        assertEquals("Ravey", service.getContact("C001").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        service.updateLastName("C001", "Sun");
        assertEquals("Sun", service.getContact("C001").getLastName());
    }

    @Test
    public void testUpdatePhone() {
        service.updatePhone("C001", "1112223333");
        assertEquals("1112223333", service.getContact("C001").getPhone());
    }

    @Test
    public void testUpdateAddress() {
        service.updateAddress("C001", "Bogor, West Java");
        assertEquals("Bogor, West Java", service.getContact("C001").getAddress());
    }

    @Test
    public void testUpdateWithInvalidValuesFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("C001", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("C001", "Abcdefghijk"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("C001", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("C001", "Abcdefghijk"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("C001", null));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("C001", "12345"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("C001", null));
        assertThrows(IllegalArgumentException.class, () ->
                service.updateAddress("C001", "1234567890123456789012345678901"));
        // Original values are preserved after rejected updates.
        Contact contact = service.getContact("C001");
        assertEquals("Draven", contact.getFirstName());
        assertEquals("Chen", contact.getLastName());
        assertEquals("0812345678", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    public void testUpdateNonexistentContactFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("NOPE", "Ravey"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("NOPE", "Sun"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("NOPE", "1112223333"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("NOPE", "1 Street"));
    }
}
