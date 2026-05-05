package app;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
class User {

    @Id
    @GeneratedValue private long personID;
    
    String name, lastName, address;

    public User (String name, String lastName, String address) {
        this.name = name;
        this.lastName = lastName;
        this.address = address;
    }
}