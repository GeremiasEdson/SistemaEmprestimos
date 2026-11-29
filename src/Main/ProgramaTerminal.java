package Main;

import java.io.IOException;
import modelo.Emprestimo;
import modelo.Item;
import modelo.ItemJaEmprestadoException;
import modelo.Pessoa;
import persistencia.RepositorioArquivoCsv;
import persistencia.RepositorioDados;
import servico.ControleEmprestimoServico;

public class ProgramaTerminal {
    public static void main(String[] args) {
        try {
            // 1. Abrir o programa carregando acervo e pessoas da pasta dados e listar acervo
            RepositorioDados repositorio = new RepositorioArquivoCsv("dados/acervo.csv", "dados/pessoas.csv");
            ControleEmprestimoServico servico = new ControleEmprestimoServico(repositorio);

            System.out.println("=== 1. ACERVO CARREGADO ===");
            for (Item item : servico.listarAcervo()) {
                System.out.println(item);
            }

            // Pega dinamicamente o primeiro item disponível e a primeira pessoa carregada
            Item itemParaEmprestar = servico.listarDisponiveis().get(0);
            Pessoa pessoaResponsavel = servico.listarPessoas().get(0);

            // 2. Fazer um empréstimo e mostrar que ficou emprestado com data prevista
            System.out.println("\n=== 2. REGISTRANDO EMPRESTIMO ===");
            Emprestimo emprestimo = null;
            try {
                emprestimo = servico.registrarEmprestimo(
                    itemParaEmprestar.getPatrimonio(), pessoaResponsavel.getMatricula());
                System.out.println("Empréstimo realizado: " + emprestimo);
                System.out.println("Situação atual do item: " + itemParaEmprestar);
            } catch (ItemJaEmprestadoException e) {
                System.out.println("Erro ao emprestar: " + e.getMessage());
            }
            // 3. Tentar emprestar o mesmo item de novo e capturar a exceção personalizada
            System.out.println("\n=== 3. TENTANDO EMPRESTAR O MESMO ITEM NOVAMENTE ===");
            try {
                servico.registrarEmprestimo(itemParaEmprestar.getPatrimonio(), pessoaResponsavel.getMatricula());
            } catch (ItemJaEmprestadoException e) {
                System.out.println("Operação recusada (exceção capturada): " + e.getMessage());
            }

            // 4. Dar baixa no empréstimo e mostrar que o item voltou a ficar disponível
            System.out.println("\n=== 4. REGISTRANDO DEVOLUCAO ===");
            double multa = servico.registrarDevolucao(emprestimo);
            System.out.println("Devolução concluída. Multa cobrada: R$ " + String.format("%.2f", multa));
            System.out.println("Situação atual do item: " + itemParaEmprestar);

        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Erro ao iniciar ou executar o sistema: " + e.getMessage());
        }
    }
}