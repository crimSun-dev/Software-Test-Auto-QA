/*
 * ContactService.java
 * Author: Draven Chen
 * Course: CS 320 - Software Test, Automation, and QA
 * Module Three Milestone - Contact Service
 *
 * Adds, deletes, and updates Contact objects held in memory.
 * Contacts are stored in a HashMap keyed by contact ID, which keeps IDs unique.
 */
import java.util.HashMap;
import java.util.Map;

public class ContactService {

    private final Map<String, Contact> contacts = new HashMap<>();

    /** Adds a contact. Throws if the contact is null or its ID is already in use. */
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists: " + contact.getContactId());
        }
        contacts.put(contact.getContactId(), contact);
    }

    /** Deletes the contact with the given ID. Throws if no such contact exists. */
    public void deleteContact(String contactId) {
        findContact(contactId);
        contacts.remove(contactId);
    }

    /** Updates the first name of the contact with the given ID. */
    public void updateFirstName(String contactId, String firstName) {
        findContact(contactId).setFirstName(firstName);
    }

    /** Updates the last name of the contact with the given ID. */
    public void updateLastName(String contactId, String lastName) {
        findContact(contactId).setLastName(lastName);
    }

    /** Updates the phone number of the contact with the given ID. */
    public void updatePhone(String contactId, String phone) {
        findContact(contactId).setPhone(phone);
    }

    /** Updates the address of the contact with the given ID. */
    public void updateAddress(String contactId, String address) {
        findContact(contactId).setAddress(address);
    }

    /** Returns the contact with the given ID, or null if none exists. */
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    // Looks up a contact and throws if it is not present.
    private Contact findContact(String contactId) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("No contact found with ID: " + contactId);
        }
        return contact;
    }
}
