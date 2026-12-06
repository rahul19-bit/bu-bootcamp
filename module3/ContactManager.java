import java.util.ArrayList;
import java.util.HashMap;

public class ContactManager {
    public static void main(String[] args) {
        HashMap<String, Contact> contacts = new HashMap<>();

        contacts.put("Ada Lovelace",
                new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Alan Turing",
                new Contact("Alan Turing", "+1 617 555 0102"));
        contacts.put("Grace Hopper",
                new Contact("Grace Hopper", "+1 617 555 0103"));
        contacts.put("Katherine Johnson",
                new Contact("Katherine Johnson", "+1 617 555 0104"));
        contacts.put("Tim Berners-Lee",
                new Contact("Tim Berners-Lee", "+1 617 555 0105"));

        System.out.println("=== Contact Lookup ===");

        Contact found = contacts.get("Ada Lovelace");
        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Contact not found.");
        }

        Contact missing = contacts.get("John Doe");
        if (missing != null) {
            System.out.println(missing);
        } else {
            System.out.println("Contact not found.");
        }

        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        System.out.println("\n=== All Contacts ===");
        for (Contact contact : sorted) {
            System.out.println(contact);
        }
    }
}
