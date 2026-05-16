import org.ucsal.model.Criatura;
import org.ucsal.model.Habilidade;
import org.ucsal.model.Item;
import org.ucsal.model.TipoElemental;
import org.ucsal.service.BatalhaService;

import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

void main() {

    final var scanner = new Scanner(System.in);

    IO.println("-------------------------------");
    IO.println("         MYTHIC CLASH          ");
    IO.println(" Batalha de Criaturas Místicas ");
    IO.println("-------------------------------");

    final var ifrit = new Criatura("Ifrit", TipoElemental.FOGO,  200, 80, 30, 60, List.of(Item.ELIXIR), List.of(Habilidade.FAGULHA, Habilidade.ESCUDO_DE_TITANIUM));
    final var leviathan = new Criatura("Leviathan", TipoElemental.AGUA, 220, 70, 40, 50, List.of(Item.ELIXIR, Item.ANTIDOTO), List.of(Habilidade.TEMPESTADE_GELIDA, Habilidade.VENDAVAL));

    IO.println();
    IO.println(ifrit.getNome() + " [" + ifrit.getElemental().name() + "] vs " + leviathan.getNome() + " [" + leviathan.getElemental().name() + "]");

    final var batalhaService = new BatalhaService();

    var turno = 1;

    while (!batalhaService.batalhaTerminou(ifrit, leviathan)) {

        IO.println();
        IO.println("             TURNO: " + turno);
        IO.println();

        imprimirStatus(ifrit, leviathan);

        IO.println();
        IO.println("Sua vez! Qual passo " + ifrit.getNome() + " deve tomar?");
        IO.println(" 1 - Atacar normalmente");
        IO.println(" 2 - Usar habilidade");
        IO.println(" 3 - Usar item");

        final var opcao = scanner.nextInt();

        switch (opcao) {

            case 1 -> batalhaService.executarAtaque(ifrit, leviathan);

            case 2 -> {

                final var habilidades = ifrit.getHabilidades();

                if (habilidades.isEmpty()) {
                    IO.println(ifrit.getNome() + " não tem habilidades disponíveis.");
                    continue;
                }

                IO.println("Escolha! Qual habilidade " + ifrit.getNome() + " vai usar?");

                final var habilidadeSize = habilidades.size();

                for (var index = 0; index < habilidadeSize; index++)
                    IO.println(" " + (index + 1) + " - " + habilidades.get(index).getNome());

                final var habilidade = scanner.nextInt();

                if (habilidade <= 0 || habilidade > habilidadeSize) {
                    IO.println("Escolha inválida!");
                    continue;
                }

                batalhaService.usarHabilidade(ifrit, leviathan, habilidades.get(habilidade - 1));

            }

            case 3 -> {

                final var itens = ifrit.getItens();

                if (itens.isEmpty()) {
                    IO.println(ifrit.getNome() + " não tem itens disponíveis.");
                    continue;
                }

                IO.println("Escolha! Qual item " + ifrit.getNome() + " vai usar?");

                final var itemSize = itens.size();

                for (var index = 0; index < itemSize; index++)
                    IO.println(" " + (index + 1) + " - " + itens.get(index).getNome());

                final var item = scanner.nextInt();

                if (item <= 0 || item > itemSize) {
                    IO.println("Escolha inválida!");
                    continue;
                }

                batalhaService.usarItem(ifrit, itens.get(item - 1));

            }

        }

        if (batalhaService.batalhaTerminou(ifrit, leviathan))
            break;

       vezDoBot(leviathan, ifrit, batalhaService);

        batalhaService.processarEfeitosDeStatus(ifrit);
        batalhaService.processarEfeitosDeStatus(leviathan);

        turno++;

    }

    scanner.close();

    IO.println();
    IO.println("Fim da Batalha! Durou " + turno + " turno(s).");

}

private void imprimirStatus(Criatura c1, Criatura c2) {

    final var c1Efeito = c1.getEfeitoStatus();

    IO.println(c1.getNome() + " - Vida: " + c1.getVida() + "/" + c1.getMaxVida() + " - Efeito: " + (c1Efeito != null ? c1Efeito.getNome() : "Nenhum"));

    final var c2Efeito = c2.getEfeitoStatus();

    IO.println(c2.getNome() + " - Vida: " + c2.getVida() + "/" + c2.getMaxVida() + " - Efeito: " + (c2Efeito != null ? c2Efeito.getNome() : "Nenhum"));

}

private void vezDoBot(Criatura c1, Criatura c2, BatalhaService batalhaService) {

    final var random = ThreadLocalRandom.current();

    final var habilidades = c1.getHabilidades();
    final var items = c1.getItens();

    final var percent = (double) c1.getVida() / c1.getMaxVida();

    if (percent < 0.3 && !items.isEmpty()) {

        batalhaService.usarItem(c1, items.getFirst());

    } else if (!habilidades.isEmpty() && random.nextDouble() < 0.4) {

        final var habilidade = habilidades.get(random.nextInt(habilidades.size()));

        batalhaService.usarHabilidade(c1, c2, habilidade);

    } else {

        batalhaService.executarAtaque(c1, c2);

    }

}