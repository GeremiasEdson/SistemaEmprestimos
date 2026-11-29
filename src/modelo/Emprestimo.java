package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private Item item;
    private Pessoa pessoa;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevista;
    private LocalDate dataDevolucao;
    private double multaCobrada;

    // Construtor mais curto delegando para o mais completo (sobrecarga)
    public Emprestimo(Item item, Pessoa pessoa) {
        this(item, pessoa, LocalDate.now());
    }

    public Emprestimo(Item item, Pessoa pessoa, LocalDate dataEmprestimo) {
        if (item == null || pessoa == null || dataEmprestimo == null) {
            throw new IllegalArgumentException("Item, pessoa e data de empréstimo são obrigatórios.");
        }
        this.item = item;
        this.pessoa = pessoa;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevista = dataEmprestimo.plusDays(item.getPrazoDias());
        this.item.marcarComoEmprestado();
    }

    public double registrarDevolucao(LocalDate dataDevolucao) {
        if (dataDevolucao == null) {
            throw new IllegalArgumentException("Data de devolução inválida.");
        }
        this.dataDevolucao = dataDevolucao;
        int diasAtraso = (int) ChronoUnit.DAYS.between(dataPrevista, dataDevolucao);
        this.multaCobrada = item.calcularMulta(diasAtraso);
        this.item.marcarComoDisponivel();
        return this.multaCobrada;
    }

    public boolean estaEmAberto() {
        return dataDevolucao == null;
    }

    public Item getItem() {
        return item;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public double getMultaCobrada() {
        return multaCobrada;
    }

    @Override
    public String toString() {
        return item.getDescricao() + " com " + pessoa.getNome() + ", previsto para " + dataPrevista;
    }
}