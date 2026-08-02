package br.com.simulator.items;

import br.com.simulator.enums.ItemType;

public class Handgun extends Item{
    public Handgun(String name, double power) {
        super(name,ItemType.WEAPON, power);
    }
}
