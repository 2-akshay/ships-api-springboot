package com.shipping.management.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "ships")
public class Ship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;



    @NotBlank(message = "Name is required")


    private String name;


    private LocalDateTime createdAt = LocalDateTime.now();



    public int getId() {
        return id;


    }
    public void setId(int id) {

        this.id = id;


    }



    public String getName() {

        return name;

    }
    public void setName(String name) {

        this.name = name;

    }


    public LocalDateTime getCreatedAt() {
        return createdAt;


    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;

    }
}
