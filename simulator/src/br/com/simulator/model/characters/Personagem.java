package br.com.simulator.model.characters;

import br.com.simulator.enums.Direcao;

abstract public class Personagem {
    private final String nome;
    private final String origem;
    private double vidaAtual;
    private double vidaMaxima;
    private double forca;
    private double defesa;
    private double velocidade;
    private double x;
    private double y;
    private Direcao direcao;

    // Constructor
    public Personagem(String nome, String origem, double vidaMaxima, double forca, double defesa,
                      double velocidade, double x, double y, Direcao direcao) {
        this.nome = nome;
        this.origem = origem;
        this.vidaAtual = vidaAtual;
        this.vidaMaxima = vidaMaxima;
        this.forca = forca;
        this.defesa = defesa;
        this.velocidade = velocidade;
        this.x = x;
        this.y = y;
        this.direcao = direcao;
    }

    public void receberDano(double dano){
        double danoFinal = dano - defesa;
        if(danoFinal < 0){
          danoFinal =0;
        }
        vidaAtual -= danoFinal;
        if (vidaAtual <= 0) {
            vidaAtual = 0;
        }
    }
    public void recuperarVida(double quantidade) {

        vidaAtual += quantidade;

        if (vidaAtual > vidaMaxima) {
            vidaAtual = vidaMaxima;
        }
    }

    public String getOrigem() {
        return origem;
    }

    public String getNome() {
        return nome;
    }

    public double getVida() {
        return vidaAtual;
    }

    public double getForca() {
        return forca;
    }

    public double getDefesa() {
        return defesa;
    }

    public double getVelocidade() {
        return velocidade;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Direcao getDirecao() {
        return direcao;
    }
    public void mover(){
        switch (direcao){
            case SUL:   // Na convenção do eixo Y usa-se += para descer o personagem.
                y += velocidade;
                break;
            case NORTE:
                y -= velocidade;
                break;
            case LESTE:
                x += velocidade;
                break;
            case OESTE:
                x -= velocidade;
                break;
        }
    }
    public void mudarDirecao(Direcao direcao){
        this.direcao = direcao;
    }

    public boolean estaVivo() {
        return vidaAtual > 0;
    }
    public double calcularDanoAtaque(){
        return forca;
    }
}
