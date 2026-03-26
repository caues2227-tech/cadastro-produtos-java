import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> produtos = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n1 - Adicionar");
            System.out.println("2 - Listar");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Nome do produto: ");
                String nome = sc.nextLine();
                produtos.add(nome);
            }

            if (opcao == 2) {
                System.out.println("Produtos:");
                for (String p : produtos) {
                    System.out.println(p);
                }
            }

        } while (opcao != 3);

        sc.close();
    }
}
