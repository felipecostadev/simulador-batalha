package org.ucsal.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Item {

    ELIXIR("Elixir de Cura") {

        @Override
        public void usar(Criatura criatura) {

            final var cura = criatura.getMaxVida() / 2;

            criatura.curar(cura);
            
            IO.println(criatura.getNome() + " usou o elixir de cura!");
        }

    },

    ANTIDOTO("Antídoto") {

        @Override
        public void usar(Criatura criatura) {

            final var efeitoStatus = criatura.getEfeitoStatus();

            if (efeitoStatus == null) {
                IO.println(criatura.getNome() + " usou Antídoto, mas não havia status para remover.");
                return;
            }

            criatura.aplicarEfeito(null);

            IO.println(criatura.getNome() + " usou Antídoto e removeu o status: " + efeitoStatus.getNome() + "!");

        }

    },

    ;

    private final String nome;

    public abstract void usar(Criatura criatura);

}