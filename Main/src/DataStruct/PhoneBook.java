/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStruct;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author audia
 */
public class PhoneBook {
    private List <Contact> contacts = new ArrayList<>();
    
    
    public String addContact(String phoneNumber, String name) {
        for (Contact contact : contacts) {
            if (contact.getName().equals(name)) {
                String oldPhone = contact.getPhoneNumber();
                contact.setPhoneNumber(phoneNumber);
                return oldPhone;
            }
        }
        contacts.add(new Contact(phoneNumber, name));
        return phoneNumber;
    }
    public void removeContact(String name) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getName().equals(name)) {
                contacts.remove(i);
                return;
            }
        }
    }

    public String getPhone(String name) {
        for (Contact contact : contacts) {
            if (contact.getName().equals(name)) {
                return contact.getPhoneNumber();
            }
        }
        return null;
    }

    public boolean containsPhone(String phoneNumber) {
        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().equals(phoneNumber)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsName(String name) {
        for (Contact contact : contacts) {
            if (contact.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    public int getContactCount() {
        return contacts.size();
    }

    public List<String> getAllContacts() {
        List<String> allContacts = new ArrayList<>();
        for (Contact contact : contacts) {
            allContacts.add(contact.getPhoneNumber() + " - " + contact.getName());
        }
        return allContacts;
    }

    public List<String> getAllPhones() {
        List<String> allPhones = new ArrayList<>();
        for (Contact contact : contacts) {
            allPhones.add(contact.getPhoneNumber());
        }
        return allPhones;
    }

    public List<String> getAllNames() {
        List<String> allNames = new ArrayList<>();
        for (Contact contact : contacts) {
            allNames.add(contact.getName());
        }
        return allNames;
    }

    public List<String> getNamesStartingWith(String prefix) {
        List<String> namesStartingWith = new ArrayList<>();
        for (Contact contact : contacts) {
            if (contact.getName().startsWith(prefix)) {
                namesStartingWith.add(contact.getName());
            }
        }
        return namesStartingWith;
    }

    
    @Override
public String toString() {
    String result = "";
    for (Contact contact : contacts) {
        result += contact.getPhoneNumber() + " - " + contact.getName() + "\n";
    }
    return result;
}
  
}
