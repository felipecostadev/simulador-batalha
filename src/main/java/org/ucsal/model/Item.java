package org.ucsal.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Item {

    POCAO("Poção") {

        @Override
        public void usar(Criatura criatura) {
            criatura.curar(50);
            System.out.println(criatura.getNome() + " usou Poção!");
        }

    };

    private final String nome;

    public abstract void usar(Criatura criatura);

}