package org.ucsal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.ucsal.model.Criatura;
import org.ucsal.model.EfeitoStatus;
import org.ucsal.model.TipoElemental;
import org.ucsal.service.BatalhaService;
import org.ucsal.service.CalculadoraElemental;
import org.ucsal.service.GerenciadorEfeitos;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class BatalhaServiceTest {

    @Mock
    private CalculadoraElemental calculadoraMock;

    @Mock
    private GerenciadorEfeitos gerenciadorMock;

    private BatalhaService batalha;

    @BeforeEach
    void aoIniciar() {
        batalha = new BatalhaService(calculadoraMock, gerenciadorMock);
    }

    @Test
    void batalhaTerminouQuandoC1Morto() {
        final var c1 = new Criatura("Morto", 0, 10, 0, 10, TipoElemental.FOGO);
        final var c2 = new Criatura("Vivo", 100, 10, 0, 10, TipoElemental.AGUA);

        assertTrue(batalha.batalhaTerminou(c1, c2));

    }

    @Test
    void batalhaTerminouQuandoC2Morto() {
        final var c1 = new Criatura("Vivo", 100, 10, 0, 10, TipoElemental.FOGO);
        final var c2 = new Criatura("Morto", 0, 10, 0, 10, TipoElemental.AGUA);

        assertTrue(batalha.batalhaTerminou(c1, c2));
    }

    @Test
    void batalhaDeveNaoTerminarComAmbosVivos() {
        final var c1 = new Criatura("A", 100, 10, 0, 10, TipoElemental.FOGO);
        final var c2 = new Criatura("B", 100, 10, 0, 10, TipoElemental.AGUA);

        assertFalse(batalha.batalhaTerminou(c1, c2));
    }


    @Test
    void deveRealizarAtaqueUsandoCalculadora() {
        final var atacante = new Criatura("A", 100, 30, 5, 10, TipoElemental.FOGO);
        final var defensor = new Criatura("B", 100, 10, 5, 5, TipoElemental.TERRA);

        when(calculadoraMock.calcularDano(atacante, defensor)).thenReturn(20);

        batalha.atacar(atacante, defensor);

        assertEquals(80, defensor.getVida());

        verify(calculadoraMock, times(1)).calcularDano(atacante, defensor);
    }

    @Test
    void ataqueComDanoZeroNaoAlteraHp() {
        final var atacante = new Criatura("A", 100, 5, 0, 10, TipoElemental.FOGO);
        final var defensor = new Criatura("B", 100, 5, 0, 5, TipoElemental.AGUA);

        when(calculadoraMock.calcularDano(atacante, defensor)).thenReturn(0);

        batalha.atacar(atacante, defensor);

        assertEquals(100, defensor.getVida());
    }

    @Test
    void deveRespeitarOrdemDeVelocidadeNaTurno() {
        final var rapido = new Criatura("Rapido", 100, 30, 0, 20, TipoElemental.FOGO);
        final var lento = new Criatura("Lento", 100, 10, 0, 5, TipoElemental.TERRA);

        when(calculadoraMock.calcularDano(rapido, lento)).thenReturn(25);
        when(calculadoraMock.calcularDano(lento, rapido)).thenReturn(5);

        batalha.realizarTurno(rapido, lento);

        assertEquals(75, lento.getVida());
        assertEquals(95, rapido.getVida());
    }

    @Test
    void deveProcessarEfeitosDeStatusDepoisDosAtaques() {
        final var c1 = new Criatura("A", 100, 10, 0, 10, TipoElemental.FOGO);
        final var c2 = new Criatura("B", 100, 10, 0, 5, TipoElemental.TERRA);

        when(calculadoraMock.calcularDano(any(), any())).thenReturn(10);

        batalha.realizarTurno(c1, c2);

        verify(gerenciadorMock, times(1)).processarTurno(c1);
        verify(gerenciadorMock, times(1)).processarTurno(c2);
    }

    @Test
    void naoDeveAtacarSeSegundoMorreuNoPrimeiroAtaque() {
        final var c1 = new Criatura("A", 100, 999, 0, 20, TipoElemental.FOGO);
        final var c2 = new Criatura("B", 50, 10, 0, 5, TipoElemental.TERRA);

        when(calculadoraMock.calcularDano(c1, c2)).thenReturn(100);

        batalha.realizarTurno(c1, c2);

        assertEquals(100, c1.getVida());

        verify(calculadoraMock, times(1)).calcularDano(c1, c2);
        verify(calculadoraMock, never()).calcularDano(c2, c1);
    }

    @Test
    void naoDeveRealizarTurnoSeBatalhaJaTerminou() {
        final var c1 = new Criatura("A", 0, 10, 0, 10, TipoElemental.FOGO);
        final var c2 = new Criatura("B", 100, 10, 0, 5, TipoElemental.AGUA);

        batalha.realizarTurno(c1, c2);

        verifyNoInteractions(calculadoraMock);
        verifyNoInteractions(gerenciadorMock);
    }

    @Test
    void deveAplicarStatusDuranteTurnoQuandoCriaturaPossuiStatus() {
        final var c1 = new Criatura("A", 100, 30, 5, 10, TipoElemental.FOGO);
        final var c2 = new Criatura("B", 100, 10, 5, 5, TipoElemental.TERRA);

        c2.aplicarEfeito(EfeitoStatus.QUEIMADO);

        when(calculadoraMock.calcularDano(any(), any())).thenReturn(10);

        batalha.realizarTurno(c1, c2);

        verify(gerenciadorMock).processarTurno(c2);
    }

}