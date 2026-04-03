package com.example.hw1int.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Product {
    private Long id;
    private String name;
    private String ram;
    private String storage;
    private String processor;
    private Double price;
    private String description;

    // Метод для получения полных характеристик
    public String getSpecs() {
        return ram + " " + storage + " " + processor;
    }
}