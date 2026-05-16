package org.ucsal.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Habilidade {

    FAGULHA("Fagulha") {

        @Override
        public void usar(Criatura c1, Criatura c2) {

            final var dano = c1.getAtaque() * 2;

            c2.receberDano(dano);
            c2.aplicarEfeito(EfeitoStatus.QUEIMADO);

            IO.println(c1.getNome() + " usou Fagulha! Causou " + dano + " de dano e queimou " + c2.getNome() + "!");

        }

    },

    VENENO("Veneno") {

        @Override
        public void usar(Criatura c1, Criatura c2) {

            c2.aplicarEfeito(EfeitoStatus.ENVENENADO);

            IO.println(c1.getNome() + " envenenou " + c2.getNome() + "!");
        }

    },

    TEMPESTADE_GELIDA("Tempestade Gélida") {

        @Override
        public void usar(Criatura c1, Criatura c2) {

            final var dano = (int) (c1.getAtaque() * 1.5);

            c2.receberDano(dano);
            c2.aplicarEfeito(EfeitoStatus.CONGELADO);

            IO.println(c1.getNome() + " usou Tempestade Gélida! Causou " + dano + " de dano e congelou " + c2.getNome() + "!");
        }
    },

    VENDAVAL("Vendaval") {

        @Override
        public void usar(Criatura c1, Criatura c2) {

            final var dano = c1.getAtaque();

            c2.receberDano(dano);
            c2.aplicarEfeito(EfeitoStatus.ATORDOADO);

            IO.println(c1.getNome() + " usou Vendaval! Causou " + dano + " de dano e atordoou " + c2.getNome() + "!");
        }

    },

    ESCUDO_DE_TITANIUM("Escudo de Titanium") {

        @Override
        public void usar(Criatura c1, Criatura c2) {

            c1.aplicarEfeito(EfeitoStatus.PROTEGIDO);

            IO.println(c1.getNome() + " usou Escudo de Titanium e ficou protegido!");

        }

    };

    private final String nome;

    public abstract void usar(Criatura c1, Criatura c2);

}