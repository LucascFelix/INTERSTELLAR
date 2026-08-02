package br.com.simulator.app;
import br.com.simulator.items.Handgun;
import br.com.simulator.enums.Direcao;
import br.com.simulator.model.characters.Player;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {
        Handgun handgun = new Handgun("Glock",30);

    Player player = new Player("Nick","Rafal36",100,100,100,100,
            50,50, Direcao.SUL,new ArrayList<>());

        player.coletarItem(handgun);
        System.out.println(player.getInventario().size());
        System.out.println(player.getInventario());
        System.out.println(handgun);
    }
}
