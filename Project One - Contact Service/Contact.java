/*
 * Contact.java
 * Author: Draven Chen
 * Course: CS 320 - Software Test, Automation, and QA
 * Module Three Milestone - Contact Service
 *
 * Represents a single contact. Every field is validated whenever it is set,
 * so a Contact can never exist in an invalid state.
 */
public class Contact {

    private static final int ID_MAX_LENGTH = 10;
    private static final int NAME_MAX_LENGTH = 10;
    private static final int PHONE_LENGTH = 10;
    private static final int ADDRESS_MAX_LENGTH = 30;

    // The contact ID is final: it is set once in the constructor and cannot be updated.
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        if (contactId == null || contactId.length() > ID_MAX_LENGTH) {
            throw new IllegalArgumentException("Invalid contact ID: must be non-null and at most "
                    + ID_MAX_LENGTH + " characters");
        }
        this.contactId = contactId;
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    // There is intentionally no setContactId method.

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.length() > NAME_MAX_LENGTH) {
            throw new IllegalArgumentException("Invalid first name: must be non-null and at most "
                    + NAME_MAX_LENGTH + " characters");
        }
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.length() > NAME_MAX_LENGTH) {
            throw new IllegalArgumentException("Invalid last name: must be non-null and at most "
                    + NAME_MAX_LENGTH + " characters");
        }
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{" + PHONE_LENGTH + "}")) {
            throw new IllegalArgumentException("Invalid phone: must be non-null and exactly "
                    + PHONE_LENGTH + " digits");
        }
        this.phone = phone;
    }

    public void setAddress(String address) {
        if (address == null || address.length() > ADDRESS_MAX_LENGTH) {
            throw new IllegalArgumentException("Invalid address: must be non-null and at most "
                    + ADDRESS_MAX_LENGTH + " characters");
        }
        this.address = address;
    }
}
