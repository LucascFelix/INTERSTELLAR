package br.com.simulator.items;

import br.com.simulator.enums.CrystalType;
import br.com.simulator.enums.ItemType;

abstract class Crystal extends Item{
     private CrystalType crystalType;

    public Crystal(String name, ItemType type, double power, CrystalType crystalType) {
        super(name, type, power);
        this.crystalType = crystalType;
    }

    public CrystalType getCrystalType() {
        return crystalType;
    }
}
