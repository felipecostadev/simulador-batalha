package org.ucsal.service;

import org.ucsal.model.Criatura;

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

    public boolean batalhaTerminou(Criatura c1, Criatura c2) {

        if (c1.isVivo() && !c2.isVivo()) {
            System.out.println("batalha terminou! c1 venceu!");
            return true;
        }


        return !c1.isVivo() || !c2.isVivo();
    }

    public void realizarTurno(Criatura c1, Criatura c2) {

        if (batalhaTerminou(c1, c2))
            return;

        final var primeiro = (c1.getVelocidade() >= c2.getVelocidade()) ? c1 : c2;
        final var segundo = (primeiro == c1) ? c2 : c1;

        atacar(primeiro, segundo);

        if (segundo.isVivo())
            atacar(segundo, primeiro);

        processarEfeitosDeStatus(primeiro);
        processarEfeitosDeStatus(segundo);

    }

    public void atacar(Criatura atacante, Criatura defensor) {

        final var danoFinal = calculadora.calcularDano(atacante, defensor);

        defensor.receberDano(danoFinal);

        System.out.println(atacante.getNome() + " causou " + danoFinal + " de dano em " + defensor.getNome());
    }

    private void processarEfeitosDeStatus(Criatura criatura) {
        gerenciador.processarTurno(criatura);
    }

}