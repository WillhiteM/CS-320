package contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    public void testValidContactCreation() {
        Contact contact = new Contact("12345", "Matt", "Smith", "1234567890", "123 Main Street");

        assertEquals("12345", contact.getContactId());
        assertEquals("Matt", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    public void testContactIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Matt", "Smith", "1234567890", "123 Main Street");
        });
    }

    @Test
    public void testContactIdCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Matt", "Smith", "1234567890", "123 Main Street");
        });
    }

    @Test
    public void testFirstNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", null, "Smith", "1234567890", "123 Main Street");
        });
    }

    @Test
    public void testFirstNameCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Christopher", "Smith", "1234567890", "123 Main Street");
        });
    }

    @Test
    public void testLastNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Matt", null, "1234567890", "123 Main Street");
        });
    }

    @Test
    public void testLastNameCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Matt", "Christopher", "1234567890", "123 Main Street");
        });
    }

    @Test
    public void testPhoneCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Matt", "Smith", null, "123 Main Street");
        });
    }

    @Test
    public void testPhoneMustBeExactlyTenDigits() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Matt", "Smith", "12345", "123 Main Street");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Matt", "Smith", "123456789A", "123 Main Street");
        });
    }

    @Test
    public void testAddressCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Matt", "Smith", "1234567890", null);
        });
    }

    @Test
    public void testAddressCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Matt", "Smith", "1234567890",
                    "123 This Address Is Definitely Too Long To Pass");
        });
    }

    @Test
    public void testUpdateFirstName() {
        Contact contact = new Contact("12345", "Matt", "Smith", "1234567890", "123 Main Street");
        contact.setFirstName("John");
        assertEquals("John", contact.getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        Contact contact = new Contact("12345", "Matt", "Smith", "1234567890", "123 Main Street");
        contact.setLastName("Jones");
        assertEquals("Jones", contact.getLastName());
    }

    @Test
    public void testUpdatePhone() {
        Contact contact = new Contact("12345", "Matt", "Smith", "1234567890", "123 Main Street");
        contact.setPhone("0987654321");
        assertEquals("0987654321", contact.getPhone());
    }

    @Test
    public void testUpdateAddress() {
        Contact contact = new Contact("12345", "Matt", "Smith", "1234567890", "123 Main Street");
        contact.setAddress("456 Oak Road");
        assertEquals("456 Oak Road", contact.getAddress());
    }
    
    @Test
    public void testFirstNameAtMaxLength() {
        Contact contact = new Contact("12345", "1234567890", "Smith", "1234567890", "123 Main Street");
        assertEquals("1234567890", contact.getFirstName());
    }

    @Test
    public void testLastNameAtMaxLength() {
        Contact contact = new Contact("12345", "Matt", "1234567890", "1234567890", "123 Main Street");
        assertEquals("1234567890", contact.getLastName());
    }

    @Test
    public void testAddressAtMaxLength() {
        Contact contact = new Contact("12345", "Matt", "Smith", "1234567890", "123456789012345678901234567890");
        assertEquals("123456789012345678901234567890", contact.getAddress());
    }

    @Test
    public void testPhoneAtExactTenDigits() {
        Contact contact = new Contact("12345", "Matt", "Smith", "0123456789", "123 Main Street");
        assertEquals("0123456789", contact.getPhone());
    }
}