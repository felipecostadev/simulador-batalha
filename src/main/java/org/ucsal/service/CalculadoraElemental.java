package org.ucsal.service;

import org.ucsal.model.Criatura;
import org.ucsal.model.TipoElemental;

public final class CalculadoraElemental {

    public double calcularMultiplicador(TipoElemental atacante, TipoElemental defensor) {
        return atacante.getVantagem(defensor);
    }

    public int calcularDano(Criatura atacante, Criatura defensor) {

        final var multiplicador = calcularMultiplicador(atacante.getTipo(), defensor.getTipo());

        final var danoBase = atacante.getAtk() - defensor.getDef();
        final var danoFinal = (int) (Math.max(1, danoBase) * multiplicador);

        return danoFinal;
    }

}