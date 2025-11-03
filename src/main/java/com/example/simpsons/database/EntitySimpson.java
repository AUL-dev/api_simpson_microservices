package com.example.simpsons.database;


import lombok.Data;

@Data
public class EntitySimpson {

    private Long id;

    private String quote;
    private String character;
    private String image;

    public static void main(String[] args) {
        EntitySimpson e = new EntitySimpson();

    }
}
