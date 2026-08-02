package br.com.simulator.items;
import br.com.simulator.enums.CrystalType;
import br.com.simulator.enums.ItemType;

public class WhiteCrystal extends Crystal{

    public WhiteCrystal() {
        super("WhiteCrystal",ItemType.CRYSTAL,10, CrystalType.WHITE);
    }
}