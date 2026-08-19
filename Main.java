import personagens.Personagem;
import itens.Item;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Personagem personagem = new Personagem(
            "Zarg",
            "Guerreiro do planeta Zarg"
        );

        Personagem personagem2 = new Personagem(
            "Zurg",
            "Guerreiro do planeta Zurg"
        );
        Item ArmadouraDeCouro = new Item (
        "armadoura de couro",
        33,
        15,
        0
        );
        Item ArmaduraDeDiamante = new Item(
            "armadura de diamante",
            67,
            70,
            1
        );
        Item EspadaDeFerro = new Item(
            "espada de ferro",
            50,
            0,
            13
        );
        Item EspadaDeDiamante = new Item(
            "espada de diamante",
            68,
            2,
            37
        );


        Scanner scanner = new Scanner(System.in);
        System.out.println("COMPRAR ITENS:");
        System.out.println("1 - Armadura de couro = 33 moedas");
        System.out.println("2 - Armadura de diamante = 67 moedas");
        System.out.println("3 - nao quero");

        int escolhaDeArmadura = scanner.nextInt();
        switch (escolhaDeArmadura) {
            case 1:
                personagem.comprarItem(ArmadouraDeCouro);
                break;

            case 2:
                personagem.comprarItem(ArmaduraDeDiamante);
                break;
            case 3:
                break;
            default:
                System.out.println("Escolha uma opção válida.");
                break;
        }
        System.out.println("1 - Espada de ferro = 50 moedas");
        System.out.println("2 - Espada de diamante = 68 moedas");
        System.out.println("3 - nao quero");
        int escolhaDeEspada = scanner.nextInt();
        switch (escolhaDeEspada) {
            case 1:
                personagem.comprarItem(EspadaDeFerro);
                break;
            case 2:
                personagem.comprarItem(EspadaDeDiamante);
                break;
            case 3:
                break;
            default:
                System.out.println("Escolha uma opção válida.");
                break;
        }
        personagem.ImprimirStatus();
        System.out.println("vamos comecar a luta!!");
        while (personagem.estaVivo() && personagem2.estaVivo()) {
            System.out.println("ESCOLHA UMA OPÇÃO");
            System.out.println("1 - ATACAR");
            System.out.println("2 - RECUPERAR VIDA obs: apenas uma vez ");
            int escolhaDeAcao = scanner.nextInt();
            switch (escolhaDeAcao) {
                case 1:
                    personagem.Atacar(personagem2);
                    System.out.println("NIVEL:" + personagem.getNivel());
                    System.out.println("MOEDAS:" + personagem.getMoedas());
                    break;
                case 2:
                    personagem.RecuperarVida();
                default:
                    System.out.println("opcao invalida");
                    continue;
            }
            if (!personagem2.estaVivo()) {
                break;
            }
            System.out.println("\nTurno de Zurg!");

            personagem2.Atacar(personagem);

        }
        if (personagem.estaVivo()) {
            System.out.println("\nZarg venceu a batalha!");
        } else {
            System.out.println("\nZurg venceu a batalha!");
        }
        scanner.close();
    }
}