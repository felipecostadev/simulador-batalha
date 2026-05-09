package org.ucsal.model;

import lombok.Getter;

@Getter
public final class Criatura {

    private String nome;
    private int hp;
    private int hpMax;
    private int atk;
    private int def;
    private int velocidade;
    private TipoElemental tipo;
    private EfeitoStatus statusAtual;

    public Criatura(String nome, int hp, int atk, int def, int velocidade, TipoElemental tipo) {
        this.nome = nome;
        this.hp = hp;
        this.hpMax = hp;
        this.atk = atk;
        this.def = def;
        this.velocidade = velocidade;
        this.tipo = tipo;
    }

    public boolean isVivo() {
        return this.hp > 0;
    }

    public void receberDano(int dano) {
        this.hp = Math.max(0, this.hp - dano);
    }

    public void curar(int quantidade) {
        this.hp = Math.min(this.hpMax, this.hp + quantidade);
    }

    public void aplicarStatus(EfeitoStatus efeito) {
        this.statusAtual = efeito;
    }

}