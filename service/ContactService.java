package com.model.contact.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.contact.model.Contact;
import com.model.contact.repository.ContactRepository;

@Service
public class ContactService {

    @Autowired
    private ContactRepository repo;

    public List<Contact> getAllContacts() {
        return repo.findAll();
    }

    public Contact saveContact(Contact contact) {
        return repo.save(contact);
    }

    public void deleteContact(Integer id) {
        repo.deleteById(id);
    }
}

