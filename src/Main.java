import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    static List<Questao> criarQuestoes() {
        List<Questao> lista = new ArrayList<>();

        lista.add(new Questao(
                "Monster Hunter é um jogo de videogame em que você é um caçador que enfrenta monstros gigantes. Qual empresa criou esse jogo?",
                "Konami", "Square Enix", "Capcom", "Bandai Namco", "C"));

        lista.add(new Questao(
                "O primeiro Monster Hunter foi lançado para o console PlayStation 2. Em que ano ele saiu?",
                "2001", "2004", "2008", "2010", "B"));

        lista.add(new Questao(
                "Cada monstro tem um poder especial, chamado de elemento. O Rathalos é um monstro vermelho voador. Qual elemento ele usa?",
                "Fogo", "Gelo", "Trovão", "Água", "A"));

        lista.add(new Questao(
                "Os monstros são divididos em tipos. Qual tipo é o mais raro e perigoso de todos?",
                "Wyvern Voador", "Leviatã", "Wyvern Dentado", "Dragão Ancião", "D"));

        lista.add(new Questao(
                "Alguns monstros têm apelidos. Qual deles é chamado de \"Rei dos Céus\"?",
                "Rathian", "Rathalos", "Diablos", "Zinogre", "B"));

        lista.add(new Questao(
                "Existem certos Monstros que são exclusivos de certos jogos nesta franquia. De qual Monster hunter aparece o Nergigante?",
                "Monster Hunter Wilds", "Monster Hunter Generation", "Monster Hunter Word", "Monster Hunter portable", "C"));

        lista.add(new Questao(
                "Qual arma é uma haste com lâmina que usa um inseto de estimação para coletar poderes dos monstros?",
                "Insect Glaive", "Switch Axe", "Lance", "Hunting Horn", "A"));

        lista.add(new Questao(
                "Qual arma permite atacar o monstro de longe, atirando flechas?",
                "Hammer", "Bow", "Lance", "Great Sword", "B"));

        lista.add(new Questao(
                "Qual arma é uma corneta gigante que toca melodias para dar bônus de força ao grupo?",
                "Long Sword", "Bow", "Lance", "Hunting Horn", "D"));

        lista.add(new Questao(
                "O caçador pode ter ajudantes que lutam ao lado dele. Como se chama o ajudante que é um gato?",
                "Palico", "Palamute", "Rathian", "Wyvern", "A"));

        lista.add(new Questao(
                "No jogo Monster Hunter Rise existe um ajudante que é um cachorro e que o caçador pode montar como se fosse um cavalo. Qual é o nome dele?",
                "Palico", "Felyne", "Palamute", "Magnamalo", "C"));

        lista.add(new Questao(
                "As armas ficam sem corte com o uso. Qual item o caçador usa para afiar a arma?",
                "Potion", "Whetstone", "Mega Nutrient", "Farcaster", "B"));

        lista.add(new Questao(
                "Quando o caçador leva dano, a vida dele diminui. Qual item ele bebe para recuperar a vida?",
                "Whetstone", "Farcaster", "Armadura", "Potion", "D"));

        lista.add(new Questao(
                "Entre uma caçada e outra, o caçador descansa em uma base. No jogo Monster Hunter Rise, qual é o nome da vila onde ele vive?",
                "Astera", "Val Habar", "Kamura", "Elgado", "C"));

        lista.add(new Questao(
                "No jogo Monster Hunter World, os caçadores ficam em uma base. Qual é o nome dela?",
                "Astera", "Kamura", "Val Habar", "Elgado", "A"));

        return lista;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Questao> lista = criarQuestoes();

        System.out.println("==========================================");
        System.out.println("Aluno: Emanuel Dias Correa");
        System.out.println("Professor: Brenno Pimenta");
        System.out.println("==========================================");
        System.out.println("QUIZ - MONSTER HUNTER");

        int acertos = 0;

        for (int i = 0; i < lista.size(); i++) {
            Questao q = lista.get(i);

            System.out.println();
            System.out.println((i + 1) + ") " + q.enunciado);
            System.out.println("A) " + q.a);
            System.out.println("B) " + q.b);
            System.out.println("C) " + q.c);
            System.out.println("D) " + q.d);

            System.out.print("Resposta: ");
            String resp = sc.nextLine().toUpperCase();

            if (resp.equals(q.correta)) {
                System.out.println("Acertou!");
                acertos++;
            } else {
                System.out.println("Errou! Era a " + q.correta);
            }
        }

        double porcentagem = acertos * 100.0 / lista.size();

        System.out.println();
        System.out.println("Acertos: " + acertos + " de " + lista.size());
        System.out.printf("Porcentagem: %.2f%%%n", porcentagem);

        switch (acertos / 5) {
            case 3:
                System.out.println("Perfeito!");
                break;
            case 2:
                System.out.println("Muito bom!");
                break;
            case 1:
                System.out.println("Dá para melhorar.");
                break;
            default:
                System.out.println("Precisa treinar mais.");
        }

        System.out.println("Obrigado por participar do Quiz!");
        sc.close();
    }
}