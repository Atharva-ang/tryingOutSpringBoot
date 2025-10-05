package com.taskmanager.taskforge.model;// First, tell Java where to find the tools we're using.
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

// This @Data annotation is from Lombok. It automatically creates
// all the boring stuff for us: getters, setters, toString(), etc.
@Data
// This @Entity annotation tells Spring Data JPA that this class
// is a blueprint for a table in our database.
@Entity
public class Board {

    // @Id says this 'id' field is the primary key for the table.
    // Think of it as a unique serial number for each board.
    @Id
    // @GeneratedValue tells the database to automatically generate this value for us.
    // We don't have to set it manually.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // This is a regular field that will become a column in our table.
    // It will store the title of our board.
    private String title;


}