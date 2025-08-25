package com.TDS;

// Classe que guarda as informações de um usuário
public class Usuario {
    // Dados do usuário
    private int id;         // número único do usuário
    private String nome;    // nome da pessoa
    private String email;   // email da pessoa
    private int idade;      // idade da pessoa

    // Construtor: cria um novo usuário já com todos os dados
    public Usuario(int id, String nome, String email, int idade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    // Esse método serve para mostrar o usuário de forma "bonita" no console
    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Email: " + email + " | Idade: " + idade;
    }

    // Métodos para acessar ou mudar os dados do usuário
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        // Aqui não deixa cadastrar idades absurdas
        if (idade > 0 && idade < 120) {
            this.idade = idade;
        } else {
            System.out.println("A idade deve ser entre 1 e 119");
        }
    }
}