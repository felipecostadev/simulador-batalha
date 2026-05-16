package org.ucsal.model;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public final class Criatura {

    private final String nome;

    private final TipoElemental elemental;

    private int vida;

    private final int maxVida;
    private final int ataque;
    private final int defesa;
    private final int velocidade;

    private EfeitoStatus efeitoStatus;

    private final List<Item> itens;
    private final List<Habilidade> habilidades;

    public Criatura(String nome, TipoElemental elemental, int vida, int ataque, int defesa, int velocidade, List<Item> itens, List<Habilidade> habilidades) {
        this.nome = nome;
        this.elemental = elemental;
        this.vida = vida;
        this.maxVida = vida;
        this.ataque = ataque;
        this.defesa = defesa;
        this.velocidade = velocidade;
        this.itens = new ArrayList<>(itens);
        this.habilidades = new ArrayList<>(habilidades);
    }

    public boolean isVivo() {
        return this.vida > 0;
    }

    public void receberDano(int dano) {
        this.vida = Math.max(0, this.vida - dano);
    }

    public void curar(int cura) {
        this.vida = Math.min(this.maxVida, this.vida + cura);
    }

    public void aplicarEfeito(EfeitoStatus efeitoStatus) {
        this.efeitoStatus = efeitoStatus;
    }

}