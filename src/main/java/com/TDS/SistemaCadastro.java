package com.TDS;

import java.util.ArrayList;
import java.util.Scanner;

// Essa classe é o "coração" do sistema de cadastro
public class SistemaCadastro {
    // Lista onde guardamos todos os usuários
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    // Esse número vai aumentando e serve para dar um ID automático
    private static int contadorId = 1;

    // O menu principal do sistema
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) { // repete até o usuário escolher "sair"
            System.out.println("===== Sistema de Cadastro de Usuários =====");
            System.out.println("1 - Cadastrar Novo Usuário");
            System.out.println("2 - Listar Todos os Usuários");
            System.out.println("3 - Buscar Usuário por ID");
            System.out.println("4 - Atualizar Usuário");
            System.out.println("5 - Remover Usuário por ID");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // limpa o "enter" que sobra do nextInt()

            switch (opcao) {
                case 1: cadastrarUsuario(scanner); break;
                case 2: listarUsuarios(); break;
                case 3: buscarUsuarioPorId(scanner); break;
                case 4: removerUsuarioPorId(scanner); break;
                case 5:
                    System.out.println("Encerrando o programa...");
                    scanner.close();
                    return; // fecha o programa
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    // ======= FUNÇÕES DO PROGRAMA =======

    // Cadastrar um novo usuário
    public static void cadastrarUsuario(Scanner scanner) {
        System.out.print("Digite o nome do usuário: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o email do usuário: ");
        String email = scanner.nextLine();

        int idade;
        while (true) {
            System.out.print("Digite a idade do usuário: ");
            idade = scanner.nextInt();
            if (idade > 0 && idade < 120) {
                break; // idade válida
            } else {
                System.out.println("Idade inválida. Deve ser entre 1 e 120.");
            }
        }

        // Cria um novo usuário e coloca na lista
        Usuario usuario = new Usuario(contadorId++, nome, email, idade);
        usuarios.add(usuario);
        System.out.println("Usuário cadastrado com sucesso.");
    }

    // Mostrar todos os usuários da lista
    public static void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
        } else {
            System.out.println("Lista de Usuários:");
            for (Usuario usuario : usuarios) {
                System.out.println(usuario);
            }
        }
    }

    // Procurar usuário pelo ID
    public static void buscarUsuarioPorId(Scanner scanner) {
        System.out.print("Digite o ID do usuário: ");
        int id = scanner.nextInt();

        Usuario usuario = buscarUsuario(id);
        if (usuario != null) {
            System.out.println("Usuário encontrado: " + usuario);
        } else {
            System.out.println("Usuário com ID " + id + " não encontrado.");
        }
    }

    // Remover um usuário pelo ID
    public static void removerUsuarioPorId(Scanner scanner) {
        System.out.print("Digite o ID do usuário para remover: ");
        int id = scanner.nextInt();

        Usuario usuario = buscarUsuario(id);
        if (usuario != null) {
            usuarios.remove(usuario);
            System.out.println("Usuário removido com sucesso!");
        } else {
            System.out.println("Usuário com ID " + id + " não encontrado.");
        }
    }

    // Procurar um usuário dentro da lista (usado pelas outras funções)
    private static Usuario buscarUsuario(int id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario; // achou o usuário
            }
        }
        return null; // não achou
    }
}