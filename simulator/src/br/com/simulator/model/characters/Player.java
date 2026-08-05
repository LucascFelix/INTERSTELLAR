package br.com.simulator.model.characters;
import br.com.simulator.enums.Direcao;
import br.com.simulator.items.Item;
import br.com.simulator.world.Spacecraft;
import java.util.ArrayList;
import java.util.List;

public class Player extends Personagem {

    private List<Item> inventario = new ArrayList<>();
    private boolean isInsideSpacecraft = false;

    public Player(String nome, String origem, double vidaMaxima, double forca, double defesa, double velocidade,
                  double x, double y, Direcao direcao, List<Item> inventario) {
        super(nome, origem, vidaMaxima, forca, defesa, velocidade, x, y, direcao);
        this.inventario = inventario;
    }

    public void coletarItem(Item item){
        inventario.add(item);
    }

    public List<Item> getInventario() {
        return inventario;
    }
    // Embarca na nava.
    public void boardSpacecraft(Spacecraft spacecraft){
        isInsideSpacecraft = true;
    }
    // Desembarcar da nave.
    public void leaveSpacecraft(){
        isInsideSpacecraft = false;
    }


   /*
    Implementar os métodos da classe Player
    andar()
    atacar()
    */
}
