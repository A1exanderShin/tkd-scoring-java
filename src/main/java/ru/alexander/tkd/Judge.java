package ru.alexander.tkd;

public class Judge {
    private int id;
    private String name;

    // Конструктор, принимающий id и name
    public Judge(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // getId()
    public int getId() {
        return id;
    }

    // getName()
    public String getName() {
        return name;
    }
}