package com.model.contact.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.model.contact.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Integer> {
}
