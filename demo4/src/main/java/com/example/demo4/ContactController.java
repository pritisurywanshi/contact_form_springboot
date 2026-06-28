package com.example.demo4;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ContactController {

    @Autowired
    private ContactRepository repository;

    @PostMapping("/submit")
    public Contact save(@RequestBody Contact contact) {
        return repository.save(contact);
    }

    @GetMapping("/contacts")
    public List<Contact> getAll() {
        return repository.findAll();
    }
}
