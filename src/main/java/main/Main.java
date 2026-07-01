package main;

import ReceitaDao.ReceitaDAO;
import receita.Receita;

import java.util.List;
import java.util.Scanner;
public class Main {

    static Scanner sc = new Scanner(System.in);
    static ReceitaDAO dao = new ReceitaDAO();

    public static void main(String[] args) {
        int opcao;

        // fica rodando o menu ate o usuario escolher sair (opcao 0)
        do {
            exibirMenu();
            opcao = lerInt("Escolha uma opcao: ");

            switch (opcao) {
                case 1 -> inserirReceita();
                case 2 -> listarReceitas();
                case 3 -> buscarReceita();
                case 4 -> atualizarReceita();
                case 5 -> deletarReceita();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opcao invalida!");
            }

            System.out.println();

        } while (opcao != 0);

        sc.close();
    }

    static void exibirMenu() {
        System.out.println("===== CRUD RECEITAS CULINARIAS =====");
        System.out.println("1 - Inserir receita");
        System.out.println("2 - Listar todas as receitas");
        System.out.println("3 - Buscar receita por ID");
        System.out.println("4 - Atualizar receita");
        System.out.println("5 - Deletar receita");
        System.out.println("0 - Sair");
    }

    static void inserirReceita() {
        System.out.println("--- Inserir nova receita ---");
        int id = lerInt("ID: ");
        String nome = lerTexto("Nome: ");
        int tempo = lerInt("Tempo de preparo (minutos): ");
        String dificuldade = lerTexto("Dificuldade (Facil/Medio/Dificil): ");
        String categoria = lerTexto("Categoria: ");

        Receita r = new Receita(id, nome, tempo, dificuldade, categoria);
        dao.inserir(r);
    }

    static void listarReceitas() {
        System.out.println("--- Lista de receitas ---");
        List<Receita> receitas = dao.listarTodas();

        if (receitas.isEmpty()) {
            System.out.println("Nenhuma receita cadastrada.");
        } else {
            for (Receita r : receitas) {
                System.out.println(r);
            }
        }
    }

    static void buscarReceita() {
        int id = lerInt("Digite o ID da receita: ");
        Receita r = dao.buscarPorId(id);

        if (r != null) {
            System.out.println(r);
        } else {
            System.out.println("Receita nao encontrada.");
        }
    }

    static void atualizarReceita() {
        int id = lerInt("Digite o ID da receita que deseja atualizar: ");
        Receita existente = dao.buscarPorId(id);

        if (existente == null) {
            System.out.println("Receita nao encontrada.");
            return;
        }

        System.out.println("--- Atualizar receita (deixa em branco se nao quiser mudar o campo) ---");

        String nome = lerTexto("Nome [" + existente.getNome() + "]: ");
        String tempoStr = lerTexto("Tempo de preparo [" + existente.getTempoPreparo() + "]: ");
        String dificuldade = lerTexto("Dificuldade [" + existente.getDificuldade() + "]: ");
        String categoria = lerTexto("Categoria [" + existente.getCategoria() + "]: ");

        if (!nome.isBlank()) existente.setNome(nome);
        if (!tempoStr.isBlank()) existente.setTempoPreparo(Integer.parseInt(tempoStr));
        if (!dificuldade.isBlank()) existente.setDificuldade(dificuldade);
        if (!categoria.isBlank()) existente.setCategoria(categoria);

        dao.atualizar(existente);
    }

    static void deletarReceita() {
        int id = lerInt("Digite o ID da receita que deseja deletar: ");
        dao.deletar(id);
    }

    // ---------- leitura do teclado ----------
    static int lerInt(String mensagem) {
        System.out.print(mensagem);
        while (!sc.hasNextInt()) {
            System.out.println("Digite um numero valido.");
            sc.next();
            System.out.print(mensagem);
        }
        int valor = sc.nextInt();
        sc.nextLine(); // limpa o resto da linha senao bagunça o proximo nextLine()
        return valor;
    }

    static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine();
    }
}