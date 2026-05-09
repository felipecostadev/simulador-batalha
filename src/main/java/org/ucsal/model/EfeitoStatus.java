package org.ucsal.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum EfeitoStatus {

    QUEIMADO("Queimado") {

        @Override
        public void aplicar(Criatura criatura) {
            final var dano = (int) (criatura.getHpMax() * 0.05);
            criatura.receberDano(dano);
            System.out.println(criatura.getNome() + " sofreu " + dano + " de dano por queimadura!");
        }

    },

    ENVENENADO("Envenenado") {

        @Override
        public void aplicar(Criatura criatura) {
            final var dano = (int) (criatura.getHpMax() * 0.07);
            criatura.receberDano(dano);
            System.out.println(criatura.getNome() + " sofreu " + dano + " de dano por veneno!");
        }

    },

    CURA("Regeneração") {

        @Override
        public void aplicar(Criatura criatura) {
            final var cura = (int) (criatura.getHpMax() * 0.05);
            criatura.curar(cura);
            System.out.println(criatura.getNome() + " recuperou " + cura + " de vida!");
        }

    };

    private final String nome;

    public abstract void aplicar(Criatura criatura);

}