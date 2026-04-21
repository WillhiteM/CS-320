package contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    @Test
    public void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1001", "Matt", "Smith", "1234567890", "123 Main Street");

        service.addContact(contact);

        assertEquals(contact, service.getContactById("1001"));
    }

    @Test
    public void testAddDuplicateContactIdFails() {
        ContactService service = new ContactService();
        Contact contact1 = new Contact("1001", "Matt", "Smith", "1234567890", "123 Main Street");
        Contact contact2 = new Contact("1001", "John", "Jones", "0987654321", "456 Oak Road");

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }

    @Test
    public void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1001", "Matt", "Smith", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.deleteContact("1001");

        assertThrows(IllegalArgumentException.class, () -> {
            service.getContactById("1001");
        });
    }

    @Test
    public void testDeleteNonexistentContactFails() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("9999");
        });
    }

    @Test
    public void testUpdateFirstName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1001", "Matt", "Smith", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updateFirstName("1001", "John");

        assertEquals("John", service.getContactById("1001").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1001", "Matt", "Smith", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updateLastName("1001", "Jones");

        assertEquals("Jones", service.getContactById("1001").getLastName());
    }

    @Test
    public void testUpdatePhone() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1001", "Matt", "Smith", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updatePhone("1001", "0987654321");

        assertEquals("0987654321", service.getContactById("1001").getPhone());
    }

    @Test
    public void testUpdateAddress() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1001", "Matt", "Smith", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updateAddress("1001", "456 Oak Road");

        assertEquals("456 Oak Road", service.getContactById("1001").getAddress());
    }

    @Test
    public void testUpdateNonexistentContactFails() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("9999", "John");
        });
    }
    
    @Test
    public void testAddNullContactFails() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(null);
        });
    }
}