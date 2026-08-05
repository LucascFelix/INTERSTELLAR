package br.com.simulator.world;

import br.com.simulator.interfaces.Controlavel;

public class Spacecraft implements Controlavel {
    private final String name = "Exodus"; // Nome da nave (Exodus)
    private final String origem = "Projeto Carter"; // Origem ou história da Nave.

    // Sistema de propulsão (cristais brancos)
    private int whiteCristal; // Qnt de cristais brancos coletados.
    private final int WhiteCristalCapacity = 10; // Necessário para 100%

    // Sistema de partida do motor interestelar (Cristais pretos).
    private int blackCrystals; // Qnt de cristais pretos coletados.
    private final int BlackCristalCapacity = 2; // Necessário para ativar a partida.

    private double fuelLevel; // Nível do combustível
    private boolean engineOn; // Motor comum Ligado/Desligado.
    private boolean interstellarEngineRead; // Motor Interestelar ativo.

    public Spacecraft() {
        this.whiteCristal = 0;
        this.blackCrystals = 0;
        this.fuelLevel = 0;
        this.engineOn = false;
        this.interstellarEngineRead = false;

    }
    @Override
    public void processarEntrada() {

    }
    @Override
    public void atualizar() {

    }

    /*
    Implementar os métodos da classe Nave

     */
}
