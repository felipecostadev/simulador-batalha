package org.ucsal.service;

import org.ucsal.model.Criatura;
import org.ucsal.model.EfeitoStatus;

public final class GerenciadorEfeitos {

    public void aplicarEfeito(Criatura criatura, EfeitoStatus efeito) {
        criatura.aplicarEfeito(efeito);

        IO.println(criatura.getNome() + " agora está com status: " + efeito.getNome());
    }

    public void processarTurno(Criatura criatura) {

        final var statusAtual = criatura.getEfeitoStatus();

        if (statusAtual == null)
            return;

        statusAtual.aplicar(criatura);
    }

    public void removerEfeito(Criatura criatura) {
        criatura.aplicarEfeito(null);
    }

}