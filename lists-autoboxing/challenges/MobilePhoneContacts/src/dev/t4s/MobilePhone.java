package dev.t4s;

import java.util.ArrayList;

public class MobilePhone {

    private String myNumber;
    private ArrayList<Contact> myContacts;

    public MobilePhone(String myNumber) {
        this.myNumber = myNumber;
        this.myContacts = new ArrayList<>();
    }

    public boolean addNewContact(Contact contact) {
        if (findContact(contact) >= 0) {
            return false;
        }

        myContacts.add(contact);
        return true;
    }

    private int findContact(Contact contact) {
        return findContact(contact.getName());
    }

    private int findContact(String contactName) {
        for (var contact : myContacts) {
            if (contact.getName().equals(contactName)) {
                return myContacts.indexOf(contact);
            }
        }
        return -1;
    }

    public boolean updateContact(Contact oldContact, Contact newContact) {
        int position = findContact(oldContact);
        if (position < 0) {
            return false;
        }

        myContacts.set(position, newContact);
        return true;
    }

    public boolean removeContact(Contact contact) {
        int position = findContact(contact);
        if (position < 0) {
            return false;
        }

        myContacts.remove(position);
        return true;
    }


    public Contact queryContact(String contactName) {
        int position = findContact(contactName);
        return position < 0 ? null : myContacts.get(position);
    }

    public void printContacts() {
        System.out.println("Contact List:");
        for (var contact : myContacts) {
            System.out.println((myContacts.indexOf(contact) + 1) +
                    ". " + contact.getName() + " -> " + contact.getPhoneNumber());
        }
    }
}
