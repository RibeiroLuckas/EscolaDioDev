package EscolaDioDev;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        ArrayList<Aluno> alunos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== Sistema de Alunos ===");
            System.out.println("1 - Inserir aluno");
            System.out.println("2 - Atualizar aluno");
            System.out.println("3 - Deletar aluno");
            System.out.println("4 - Listar alunos");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // consumir ENTER

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Curso: ");
                    String curso = sc.nextLine();
                    alunos.add(new Aluno(nome, idade, curso));
                    System.out.println("Aluno inserido!");
                    break;

                case 2:
                    System.out.print("Digite o nome do aluno a atualizar: ");
                    String nomeAtualizar = sc.nextLine();
                    boolean encontrado = false;
                    for (Aluno a : alunos) {
                        if (a.getNome().equalsIgnoreCase(nomeAtualizar)) {
                            System.out.print("Novo nome: ");
                            a.setNome(sc.nextLine());
                            System.out.print("Nova idade: ");
                            a.setIdade(sc.nextInt());
                            sc.nextLine();
                            System.out.print("Novo curso: ");
                            a.setCurso(sc.nextLine());
                            System.out.println("Aluno atualizado!");
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Aluno não encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Digite o nome do aluno a deletar: ");
                    String nomeDeletar = sc.nextLine();
                    boolean removed = alunos.removeIf(a -> a.getNome().equalsIgnoreCase(nomeDeletar));
                    if (removed) {
                        System.out.println("Aluno deletado!");
                    } else {
                        System.out.println("Aluno não encontrado.");
                    }
                    break;

                case 4:
                    System.out.println("\nLista de alunos:");
                    for (Aluno a : alunos) {
                        System.out.println(a);
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
