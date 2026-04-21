package com.example.madproject;

public class Accessory {
    public String id;
    public String name;
    public String image;
    public String description;
    public PhoneType type;

    public Accessory(String id, String name, String image, String description, PhoneType type) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.description = description;
        this.type = type;
    }
}