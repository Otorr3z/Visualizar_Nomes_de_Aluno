package view;

import controller.EscolaController;
import java.util.Scanner;

public class EscolaView {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EscolaController controller = new EscolaController();

        System.out.println("=== SISTEMA ESCOLAR ===");

        int opcao;
        do {
            System.out.println("\n1 - Adicionar aluno");
            System.out.println("2 - Visualizar alunos por letra");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do aluno: ");
                    String nome = sc.nextLine();
                    controller.adicionarAluno(nome);
                    System.out.println("Aluno adicionado com sucesso!");
                    break;

                case 2:
                    System.out.print("Digite a letra desejada (A-Z): ");
                    char letra = sc.next().toUpperCase().charAt(0);
                    controller.mostrarAlunosPorLetra(letra);
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
