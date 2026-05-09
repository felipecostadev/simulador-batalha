package org.ucsal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.ucsal.model.Criatura;
import org.ucsal.model.EfeitoStatus;
import org.ucsal.model.TipoElemental;
import org.ucsal.service.GerenciadorEfeitos;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GerenciadorEfeitosTest {

    @Mock
    private Criatura criaturaFake;

    private final GerenciadorEfeitos gerenciador = new GerenciadorEfeitos();

    @Test
    void deveInvocarAplicarStatusNaCriatura() {
        gerenciador.aplicarEfeito(criaturaFake, EfeitoStatus.QUEIMADO);

        verify(criaturaFake, times(1)).aplicarStatus(EfeitoStatus.QUEIMADO);
    }

    @Test
    void deveInvocarAplicarStatusNullAoRemoverEfeito() {
        gerenciador.removerEfeito(criaturaFake);

        verify(criaturaFake, times(1)).aplicarStatus(null);
    }

    @Test
    void processarTurnoNaoFazNadaSemStatus() {
        when(criaturaFake.getStatusAtual()).thenReturn(null);

        gerenciador.processarTurno(criaturaFake);

        verify(criaturaFake, never()).getNome();
    }

    @Test
    void processarTurnoAplicaEfeitoQuandoHaStatus() {
        when(criaturaFake.getStatusAtual()).thenReturn(EfeitoStatus.QUEIMADO);
        when(criaturaFake.getNome()).thenReturn("Criatura Fake");
        when(criaturaFake.getHpMax()).thenReturn(100);

        gerenciador.processarTurno(criaturaFake);

        verify(criaturaFake, atLeastOnce()).receberDano(anyInt());
    }

    @Test
    void deveAplicarStatusNaCriatura() {
        final var criatura = new Criatura("Teste", 100, 10, 10, 10, TipoElemental.FOGO);

        gerenciador.aplicarEfeito(criatura, EfeitoStatus.QUEIMADO);

        assertNotNull(criatura.getStatusAtual());
        assertEquals(EfeitoStatus.QUEIMADO, criatura.getStatusAtual());
    }

    @Test
    void deveCausarDanoPorQueimaduraAoProcessarTurno() {
        final var criatura = new Criatura("Teste", 100, 10, 10, 10, TipoElemental.FOGO);

        gerenciador.aplicarEfeito(criatura, EfeitoStatus.QUEIMADO);
        gerenciador.processarTurno(criatura);

        assertEquals(95, criatura.getHp());
    }

    @Test
    void deveCausarDanoPorVenenoAoProcessarTurno() {
        final var criatura = new Criatura("Teste", 100, 10, 10, 10, TipoElemental.AGUA);

        gerenciador.aplicarEfeito(criatura, EfeitoStatus.ENVENENADO);
        gerenciador.processarTurno(criatura);

        assertEquals(93, criatura.getHp());
    }

    @Test
    void deveCurarAoProcessarTurnoComRegeneracao() {
        final var criatura = new Criatura("Teste", 100, 10, 10, 10, TipoElemental.LUZ);

        criatura.receberDano(50);
        gerenciador.aplicarEfeito(criatura, EfeitoStatus.CURA);
        gerenciador.processarTurno(criatura);

        assertEquals(55, criatura.getHp());
    }

    @Test
    void deveRemoverStatus() {
        final var criatura = new Criatura("Teste", 100, 10, 10, 10, TipoElemental.FOGO);

        gerenciador.aplicarEfeito(criatura, EfeitoStatus.QUEIMADO);
        gerenciador.removerEfeito(criatura);

        assertNull(criatura.getStatusAtual());
    }
    
}