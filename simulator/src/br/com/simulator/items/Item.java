package br.com.simulator.items;

import br.com.simulator.enums.ItemType;

public abstract class Item {
    private final String name;
    private final ItemType type;
    private double power;

    //Constructor

    public Item(String name, ItemType type, double power) {
        this.name = name;
        this.type = type;
        this.power = power;
    }
    @Override
    public String toString() {
        return "Item: " + name +
                ", Tipo: " + type +
                ", Poder: " + power;
    }
}
