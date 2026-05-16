package org.ucsal.service;

import org.ucsal.model.Criatura;
import org.ucsal.model.EfeitoStatus;
import org.ucsal.model.Habilidade;
import org.ucsal.model.Item;

public final class BatalhaService {

    private final CalculadoraElemental calculadora;
    private final GerenciadorEfeitos gerenciador;

    public BatalhaService(CalculadoraElemental calculadora, GerenciadorEfeitos gerenciador) {
        this.calculadora = calculadora;
        this.gerenciador = gerenciador;
    }

    public BatalhaService() {
        this(new CalculadoraElemental(), new GerenciadorEfeitos());
    }

    public boolean batalhaTerminou(Criatura atacante, Criatura defensor) {

        if (!defensor.isVivo()) {
            IO.println("Batalha encerrada! " + atacante.getNome() + " venceu!");
            return true;
        }

        if (!atacante.isVivo()) {
            IO.println("Batalha encerrada! " + defensor.getNome() + " venceu!");
            return true;
        }

        return false;
    }

    public void realizarTurno(Criatura atacante, Criatura defensor) {

        if (batalhaTerminou(atacante, defensor))
            return;

        final var primeiro = (atacante.getVelocidade() >= defensor.getVelocidade()) ? atacante : defensor;
        final var segundo = (primeiro == atacante) ? defensor : atacante;

        executarAtaque(primeiro, segundo);

        if (segundo.isVivo())
            executarAtaque(segundo, primeiro);

        processarEfeitosDeStatus(primeiro);
        processarEfeitosDeStatus(segundo);

    }

    public void executarAtaque(Criatura atacante, Criatura defensor) {

        final var efeitoStatus = atacante.getEfeitoStatus();

        if (efeitoStatus == EfeitoStatus.CONGELADO) {

            atacante.aplicarEfeito(null);

            IO.println(atacante.getNome() + " está congelado e perdeu o turno!");

            return;
        }

        if (efeitoStatus == EfeitoStatus.ATORDOADO) {

            atacante.aplicarEfeito(null);

            IO.println(atacante.getNome() + " está atordoado e falhou o ataque!");

            return;
        }

        atacar(atacante, defensor);

    }

    public void atacar(Criatura atacante, Criatura defensor) {

        var danoFinal = calculadora.calcularDano(atacante, defensor);

        if (defensor.getEfeitoStatus() == EfeitoStatus.PROTEGIDO) {

            danoFinal = danoFinal / 2;

            IO.println(defensor.getNome() + " está protegido! Dano reduzido para " + danoFinal + "!");
        }

        defensor.receberDano(danoFinal);

        IO.println(atacante.getNome() + " causou " + danoFinal + " de dano em " + defensor.getNome() + " [" + atacante.getElemental().name() + " vs " + defensor.getElemental().name() + "]");

    }

    public void usarHabilidade(Criatura criatura, Criatura alvo, Habilidade habilidade) {
        habilidade.usar(criatura, alvo);
    }

    public void usarItem(Criatura criatura, Item item) {

        item.usar(criatura);

        criatura.getItens().remove(item);

    }

    public void processarEfeitosDeStatus(Criatura criatura) {
        gerenciador.processarTurno(criatura);
    }

}