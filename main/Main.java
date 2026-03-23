package main;

import service.SistemaService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SistemaService sistema = new SistemaService();

        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Cadastrar evento");
            System.out.println("3 - Listar eventos");
            System.out.println("4 - Participar de evento");
            System.out.println("5 - Cancelar participação");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Senha: ");
                    String senha = sc.nextLine();

                    sistema.cadastrarUsuario(nome, email, senha);
                    break;

                case 2:
                    System.out.print("Nome do evento: ");
                    String nomeEvento = sc.nextLine();

                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();

                    System.out.print("Data (yyyy-MM-dd HH:mm): ");
                    String data = sc.nextLine();

                    LocalDateTime horario = LocalDateTime.parse(
                            data, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
                    );

                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();

                    sistema.cadastrarEvento(nomeEvento, endereco, categoria, horario, descricao);
                    break;

                case 3:
                    sistema.listarEventos();
                    break;

                case 4:
                    sistema.listarEventos();

                    System.out.print("Escolha evento: ");
                    int ev = sc.nextInt();

                    System.out.print("Escolha usuário (0 = primeiro): ");
                    int us = sc.nextInt();

                    sistema.participarEvento(ev, us);
                    break;

                case 5:
                    sistema.listarEventos();

                    System.out.print("Evento: ");
                    int ev2 = sc.nextInt();

                    System.out.print("Usuário: ");
                    int us2 = sc.nextInt();

                    sistema.cancelarParticipacao(ev2, us2);
                    break;

            }

        } while (opcao != 0);

        sc.close();
    }
}
