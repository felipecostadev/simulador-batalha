package org.ucsal.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Habilidade {

    BOLA_DE_FOGO("Bola de Fogo") {

        @Override
        public void usar(Criatura c1, Criatura c2) {

            final var dano = c1.getAtk() * 2;
            c2.receberDano(dano);
            c2.aplicarStatus(EfeitoStatus.QUEIMADO);

            System.out.println(c1.getNome() + " usou Bola de Fogo!");
        }

    },

    VENENO("Veneno") {

        @Override
        public void usar(Criatura c1, Criatura c2) {
            c2.aplicarStatus(EfeitoStatus.ENVENENADO);
            System.out.println(c1.getNome() + " envenenou o alvo!");
        }

    },

    CURA("Cura") {

        @Override
        public void usar(Criatura c1, Criatura c2) {
            c1.curar(30);
            System.out.println(c1.getNome() + " se curou!");
        }

    };

    private final String nome;

    public abstract void usar(Criatura c1, Criatura c2);

}