package servico;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import modelo.Emprestimo;
import modelo.Item;
import modelo.ItemJaEmprestadoException;
import modelo.Pessoa;
import persistencia.RepositorioDados;

public class ControleEmprestimoServico {
    private ArrayList<Item> acervo;
    private ArrayList<Pessoa> pessoas;
    private ArrayList<Emprestimo> emprestimos;
    private RepositorioDados repositorio;

    public ControleEmprestimoServico(RepositorioDados repositorio) throws IOException {
        if (repositorio == null) {
            throw new IllegalArgumentException("Repositório não pode ser nulo.");
        }
        this.repositorio = repositorio;
        this.acervo = repositorio.carregarAcervo();
        this.pessoas = repositorio.carregarPessoas();
        this.emprestimos = new ArrayList<>();
    }

    public void cadastrarItem(Item novoItem) throws IOException {
        if (novoItem == null) {
            throw new IllegalArgumentException("Item inválido.");
        }
        if (buscarItemPorPatrimonio(novoItem.getPatrimonio()) != null) {
            throw new IllegalArgumentException("Já existe item com o patrimônio " + novoItem.getPatrimonio());
        }
        acervo.add(novoItem);
        repositorio.salvarAcervo(acervo);
    }

    public Emprestimo registrarEmprestimo(String patrimonio, String matricula) throws ItemJaEmprestadoException {
        Item item = buscarItemPorPatrimonio(patrimonio);
        if (item == null) {
            throw new IllegalArgumentException("Item não encontrado: " + patrimonio);
        }
        if (!item.isDisponivel()) {
            throw new ItemJaEmprestadoException("O item " + item.getPatrimonio() + " já está emprestado.");
        }

        Pessoa pessoa = buscarPessoaPorMatricula(matricula);
        if (pessoa == null) {
            throw new IllegalArgumentException("Pessoa não encontrada: " + matricula);
        }

        Emprestimo emprestimo = new Emprestimo(item, pessoa);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    // Sobrecarga 1: devolução passando o objeto Emprestimo (útil na UI)
    public double registrarDevolucao(Emprestimo emprestimo) {
        if (emprestimo == null || !emprestimo.estaEmAberto()) {
            throw new IllegalArgumentException("Empréstimo inválido ou já devolvido.");
        }
        return emprestimo.registrarDevolucao(LocalDate.now());
    }

    // Sobrecarga 2: devolução buscando pelo patrimônio do item
    public double registrarDevolucao(String patrimonio) {
        for (Emprestimo emp : emprestimos) {
            if (emp.estaEmAberto() && emp.getItem().getPatrimonio().equalsIgnoreCase(patrimonio)) {
                return registrarDevolucao(emp);
            }
        }
        throw new IllegalArgumentException("Nenhum empréstimo em aberto para o patrimônio: " + patrimonio);
    }

    // Busca por critério
    public Item buscarItemPorPatrimonio(String patrimonio) {
        for (Item item : acervo) {
            if (item.getPatrimonio().equalsIgnoreCase(patrimonio)) {
                return item;
            }
        }
        return null;
    }

    public Pessoa buscarPessoaPorMatricula(String matricula) {
        for (Pessoa pessoa : pessoas) {
            if (pessoa.getMatricula().equalsIgnoreCase(matricula)) {
                return pessoa;
            }
        }
        return null;
    }

    // Filtros
    public List<Item> listarDisponiveis() {
        List<Item> disponiveis = new ArrayList<>();
        for (Item item : acervo) {
            if (item.isDisponivel()) {
                disponiveis.add(item);
            }
        }
        return Collections.unmodifiableList(disponiveis);
    }

    public List<Emprestimo> listarEmprestimosEmAberto() {
        List<Emprestimo> abertos = new ArrayList<>();
        for (Emprestimo emp : emprestimos) {
            if (emp.estaEmAberto()) {
                abertos.add(emp);
            }
        }
        return Collections.unmodifiableList(abertos);
    }

    // Total acumulado
    public double calcularTotalMultas() {
        double total = 0.0;
        for (Emprestimo emp : emprestimos) {
            total += emp.getMultaCobrada();
        }
        return total;
    }

    // Listas protegidas (não devolve o ArrayList cru)
    public List<Item> listarAcervo() {
        return Collections.unmodifiableList(acervo);
    }

    public List<Pessoa> listarPessoas() {
        return Collections.unmodifiableList(pessoas);
    }
}