package org.ucsal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.ucsal.model.Criatura;
import org.ucsal.model.TipoElemental;
import org.ucsal.service.CalculadoraElemental;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CalculadoraElementalTest {

    @Mock
    private Criatura atacanteMock;

    @Mock
    private Criatura defensorMock;

    private final CalculadoraElemental calculadora = new CalculadoraElemental();

    @Test
    void deveAplicarVantagemFogoContraTerra() {
        final var resultado = calculadora.calcularMultiplicador(TipoElemental.FOGO, TipoElemental.TERRA);
        assertEquals(2.0, resultado);
    }

    @Test
    void deveAplicarDesvantagemFogoContraAgua() {
        final var resultado = calculadora.calcularMultiplicador(TipoElemental.FOGO, TipoElemental.AGUA);
        assertEquals(0.5, resultado);
    }

    @Test
    void deveRetornarMultiplicadorNeutro() {
        final var resultado = calculadora.calcularMultiplicador(TipoElemental.FOGO, TipoElemental.LUZ);
        assertEquals(1.0, resultado);
    }

    @Test
    void deveAplicarVantagemAguaContraFogo() {
        assertEquals(2.0, calculadora.calcularMultiplicador(TipoElemental.AGUA, TipoElemental.FOGO));
    }

    @Test
    void deveAplicarVantagemTerraContraAr() {
        assertEquals(2.0, calculadora.calcularMultiplicador(TipoElemental.TERRA, TipoElemental.AR));
    }

    @Test
    void deveAplicarVantagemLuzContraTrevas() {
        assertEquals(2.0, calculadora.calcularMultiplicador(TipoElemental.LUZ, TipoElemental.TREVAS));
    }

    @Test
    void deveAplicarVantagemTrevasContraLuz() {
        assertEquals(2.0, calculadora.calcularMultiplicador(TipoElemental.TREVAS, TipoElemental.LUZ));
    }

    @Test
    void deveCalcularDanoComVantagemElementalViaMock() {
        when(atacanteMock.getTipo()).thenReturn(TipoElemental.FOGO);
        when(defensorMock.getTipo()).thenReturn(TipoElemental.TERRA);
        when(atacanteMock.getAtk()).thenReturn(30);
        when(defensorMock.getDef()).thenReturn(10);

        final var dano = calculadora.calcularDano(atacanteMock, defensorMock);

        assertEquals(40, dano);
    }

    @Test
    void deveCalcularDanoComDesvantagemElemental() {
        when(atacanteMock.getTipo()).thenReturn(TipoElemental.FOGO);
        when(defensorMock.getTipo()).thenReturn(TipoElemental.AGUA);
        when(atacanteMock.getAtk()).thenReturn(30);
        when(defensorMock.getDef()).thenReturn(10);

        final var dano = calculadora.calcularDano(atacanteMock, defensorMock);

        assertEquals(10, dano);
    }

    @Test
    void danoMinimoDeveSerUm() {
        when(atacanteMock.getTipo()).thenReturn(TipoElemental.FOGO);
        when(defensorMock.getTipo()).thenReturn(TipoElemental.LUZ);
        when(atacanteMock.getAtk()).thenReturn(5);
        when(defensorMock.getDef()).thenReturn(100);

        final var dano = calculadora.calcularDano(atacanteMock, defensorMock);

        assertEquals(1, dano);
    }

    @Test
    void danoNaoDeveSerNegativo() {
        when(atacanteMock.getTipo()).thenReturn(TipoElemental.AGUA);
        when(defensorMock.getTipo()).thenReturn(TipoElemental.AR);
        when(atacanteMock.getAtk()).thenReturn(1);
        when(defensorMock.getDef()).thenReturn(999);

        final var dano = calculadora.calcularDano(atacanteMock, defensorMock);

        assertTrue(dano >= 1);
    }

}