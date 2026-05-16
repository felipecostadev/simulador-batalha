package org.ucsal.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum EfeitoStatus {

    QUEIMADO("Queimado") {

        @Override
        public void aplicar(Criatura criatura) {

            final var dano = (int) (criatura.getMaxVida() * 0.05);

            criatura.receberDano(dano);

            IO.println(criatura.getNome() + " sofreu " + dano + " de dano por queimadura!");
        }

    },

    ENVENENADO("Envenenado") {

        @Override
        public void aplicar(Criatura criatura) {

            final var dano = (int) (criatura.getMaxVida() * 0.07);

            criatura.receberDano(dano);

            IO.println(criatura.getNome() + " sofreu " + dano + " de dano por veneno!");

        }

    },

    CONGELADO("Congelado") {

        @Override
        public void aplicar(Criatura criatura) {

            criatura.aplicarEfeito(null);

            IO.println(criatura.getNome() + " está congelado e não pode agir!");

        }

    },

    ATORDOADO("Atordoado") {

        @Override
        public void aplicar(Criatura criatura) {

            criatura.aplicarEfeito(null);

            IO.println(criatura.getNome() + " está atordoado!");

        }

    },

    PROTEGIDO("Protegido") {

        @Override
        public void aplicar(Criatura criatura) {

            criatura.aplicarEfeito(null);

            IO.println(criatura.getNome() + " está protegido! Dano reduzido em 50%!");

        }

    };

    private final String nome;

    public abstract void aplicar(Criatura criatura);

}