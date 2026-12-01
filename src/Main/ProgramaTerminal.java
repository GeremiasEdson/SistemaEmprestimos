package Main;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import modelo.Emprestimo;
import modelo.Item;
import modelo.ItemJaEmprestadoException;
import modelo.Pessoa;
import persistencia.RepositorioArquivoCsv;
import persistencia.RepositorioDados;
import servico.ControleEmprestimoServico;

public class ProgramaTerminal {
    public static void main(String[] args) {
        try (Scanner leitor = new Scanner(System.in)) {
            RepositorioDados repositorio = new RepositorioArquivoCsv("dados/acervo.csv", "dados/pessoas.csv");
            ControleEmprestimoServico servico = new ControleEmprestimoServico(repositorio);

            boolean executando = true;
            while (executando) {
                System.out.println("\n=== MENU DO LABORATORIO ===");
                System.out.println("1 - Listar todo o acervo");
                System.out.println("2 - Ver apenas itens disponiveis");
                System.out.println("3 - Ver pessoas cadastradas");
                System.out.println("4 - Registrar emprestimo");
                System.out.println("5 - Tentar emprestar um item ja emprestado (teste excecao)");
                System.out.println("6 - Registrar devolucao");
                System.out.println("7 - Listar emprestimos em aberto");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opcao: ");

                String opcao = leitor.nextLine().trim();

                switch (opcao) {
                    case "1" -> {
                        System.out.println("\n--- ACERVO COMPLETO ---");
                        for (Item item : servico.listarAcervo()) {
                            System.out.println(item);
                        }
                    }
                    case "2" -> {
                        System.out.println("\n--- ITENS DISPONIVEIS ---");
                        List<Item> disponiveis = servico.listarDisponiveis();
                        if (disponiveis.isEmpty()) {
                            System.out.println("Nenhum item disponivel no momento.");
                        } else {
                            for (int i = 0; i < disponiveis.size(); i++) {
                                System.out.println((i + 1) + ". " + disponiveis.get(i));
                            }
                        }
                    }
                    case "3" -> {
                        System.out.println("\n--- PESSOAS CADASTRADAS ---");
                        List<Pessoa> pessoas = servico.listarPessoas();
                        for (int i = 0; i < pessoas.size(); i++) {
                            System.out.println((i + 1) + ". " + pessoas.get(i));
                        }
                    }
                    case "4" -> {
                        List<Item> disponiveis = servico.listarDisponiveis();
                        if (disponiveis.isEmpty()) {
                            System.out.println("Nao ha itens disponiveis para emprestimo.");
                            break;
                        }

                        System.out.println("\nEscolha um item disponivel:");
                        for (int i = 0; i < disponiveis.size(); i++) {
                            System.out.println((i + 1) + ". " + disponiveis.get(i));
                        }
                        System.out.print("Numero do item: ");
                        int idxItem = Integer.parseInt(leitor.nextLine().trim()) - 1;

                        List<Pessoa> pessoas = servico.listarPessoas();
                        System.out.println("\nEscolha a pessoa:");
                        for (int i = 0; i < pessoas.size(); i++) {
                            System.out.println((i + 1) + ". " + pessoas.get(i));
                        }
                        System.out.print("Numero da pessoa: ");
                        int idxPessoa = Integer.parseInt(leitor.nextLine().trim()) - 1;

                        if (idxItem < 0 || idxItem >= disponiveis.size() || idxPessoa < 0
                                || idxPessoa >= pessoas.size()) {
                            System.out.println("Selecao invalida.");
                            break;
                        }

                        Item itemEscolhido = disponiveis.get(idxItem);
                        Pessoa pessoaEscolhida = pessoas.get(idxPessoa);

                        try {
                            Emprestimo emp = servico.registrarEmprestimo(
                                    itemEscolhido.getPatrimonio(), pessoaEscolhida.getMatricula());
                            System.out.println("Emprestimo registrado: " + emp);
                            System.out.println("Estado atual: " + itemEscolhido);
                        } catch (ItemJaEmprestadoException e) {
                            System.out.println("Falha: " + e.getMessage());
                        }
                    }
                    case "5" -> {
                        System.out.print("Digite o patrimonio do item emprestado (ex: PAT-1001): ");
                        String pat = leitor.nextLine().trim();
                        System.out.print("Digite a matricula da pessoa: ");
                        String mat = leitor.nextLine().trim();
                        try {
                            servico.registrarEmprestimo(pat, mat);
                        } catch (ItemJaEmprestadoException e) {
                            System.out.println("Excecao capturada: " + e.getMessage());
                        }
                    }
                    case "6" -> {
                        List<Emprestimo> abertos = servico.listarEmprestimosEmAberto();
                        if (abertos.isEmpty()) {
                            System.out.println("Nao ha emprestimos em aberto.");
                            break;
                        }
                        System.out.println("\nEscolha o emprestimo para devolver:");
                        for (int i = 0; i < abertos.size(); i++) {
                            System.out.println((i + 1) + ". " + abertos.get(i));
                        }
                        System.out.print("Numero do emprestimo: ");
                        int idxEmp = Integer.parseInt(leitor.nextLine().trim()) - 1;
                        if (idxEmp < 0 || idxEmp >= abertos.size()) {
                            System.out.println("Selecao invalida.");
                            break;
                        }
                        Emprestimo emp = abertos.get(idxEmp);
                        double multa = servico.registrarDevolucao(emp);
                        System.out.println("Devolucao registrada. Multa: R$ " + String.format("%.2f", multa));
                        System.out.println("Estado atual do item: " + emp.getItem());
                    }
                    case "7" -> {
                        System.out.println("\n--- EMPRESTIMOS EM ABERTO ---");
                        List<Emprestimo> abertos = servico.listarEmprestimosEmAberto();
                        if (abertos.isEmpty()) {
                            System.out.println("Nenhum emprestimo em aberto.");
                        } else {
                            for (Emprestimo emp : abertos) {
                                System.out.println(emp);
                            }
                        }
                    }
                    case "0" -> executando = false;
                    default -> System.out.println("Opcao invalida.");
                }
            }
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}