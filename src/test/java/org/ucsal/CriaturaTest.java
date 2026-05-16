package org.ucsal;

import org.junit.jupiter.api.Test;
import org.ucsal.model.Criatura;
import org.ucsal.model.EfeitoStatus;
import org.ucsal.model.TipoElemental;

import static org.junit.jupiter.api.Assertions.*;

public class CriaturaTest {

    @Test
    void deveReceberDanoCorretamente() {
        final var criatura = new Criatura("Teste", 100, 10, 10, 10, TipoElemental.FOGO);

        criatura.receberDano(30);

        assertEquals(70, criatura.getVida());
    }

    @Test
    void naoDeveFicarComHpNegativo() {
        final var criatura = new Criatura("Teste", 100, 10, 10, 10, TipoElemental.FOGO);

        criatura.receberDano(200);

        assertEquals(0, criatura.getVida());
    }

    @Test
    void deveCurarCorretamente() {
        final var criatura = new Criatura("Teste", 100, 10, 10, 10, TipoElemental.FOGO);

        criatura.receberDano(50);
        criatura.curar(30);

        assertEquals(80, criatura.getVida());
    }

    @Test
    void naoDeveUltrapassarHpMax() {
        final var criatura = new Criatura("Teste", 100, 10, 10, 10, TipoElemental.FOGO);

        criatura.curar(50);

        assertEquals(100, criatura.getVida());
    }

    @Test
    void deveEstarVivoComHpPositivo() {
        final var criatura = new Criatura("Vivo", 50, 10, 10, 10, TipoElemental.AGUA);

        assertTrue(criatura.isVivo());
    }

    @Test
    void deveEstarMortoComHpZero() {
        final var criatura = new Criatura("Morto", 100, 10, 10, 10, TipoElemental.TERRA);

        criatura.receberDano(100);

        assertFalse(criatura.isVivo());
    }

    @Test
    void deveAplicarEfeitoCorretamente() {
        final var criatura = new Criatura("Teste", 100, 10, 10, 10, TipoElemental.LUZ);

        criatura.aplicarEfeito(EfeitoStatus.ENVENENADO);

        assertEquals(EfeitoStatus.ENVENENADO, criatura.getEfeitoStatus());
    }

    @Test
    void deveSubstituirStatusAnterior() {
        final var criatura = new Criatura("Teste", 100, 10, 10, 10, TipoElemental.TREVAS);

        criatura.aplicarEfeito(EfeitoStatus.QUEIMADO);
        criatura.aplicarEfeito(EfeitoStatus.ENVENENADO);

        assertEquals(EfeitoStatus.ENVENENADO, criatura.getEfeitoStatus());
    }

    @Test
    void hpMaxDeveSerIgualAoHpInicial() {
        final var criatura = new Criatura("Teste", 150, 10, 10, 10, TipoElemental.AR);

        assertEquals(150, criatura.getMaxVida());
    }
    
}