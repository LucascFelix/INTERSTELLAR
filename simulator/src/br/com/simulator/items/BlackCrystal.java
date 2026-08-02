package br.com.simulator.items;

import br.com.simulator.enums.CrystalType;
import br.com.simulator.enums.ItemType;

public class BlackCrystal extends Crystal{
    public BlackCrystal(){
        super("BlackCrystal", ItemType.CRYSTAL,50, CrystalType.BLACK);
    }
}
