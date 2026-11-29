package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import modelo.Item;
import modelo.KitDeComponentes;
import modelo.Notebook;
import modelo.Pessoa;
import modelo.Projetor;

public class RepositorioArquivoCsv implements RepositorioDados {
    private String caminhoAcervo;
    private String caminhoPessoas;

    public RepositorioArquivoCsv(String caminhoAcervo, String caminhoPessoas) {
        this.caminhoAcervo = caminhoAcervo;
        this.caminhoPessoas = caminhoPessoas;
    }

    @Override
    public ArrayList<Item> carregarAcervo() throws IOException {
        ArrayList<Item> itens = new ArrayList<>();
        File arquivo = new File(caminhoAcervo);
        if (!arquivo.exists()) {
            throw new IOException("Arquivo de acervo não encontrado: " + caminhoAcervo);
        }

        try (BufferedReader leitor = new BufferedReader(new FileReader(arquivo, StandardCharsets.UTF_8))) {
            String linha;
            int numeroLinha = 0;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                String linhaLimpa = linha.trim();
                if (linhaLimpa.isEmpty() || linhaLimpa.startsWith("#")) {
                    continue;
                }

                String[] partes = linhaLimpa.split(";");
                if (partes.length != 3) {
                    throw new IllegalArgumentException(
                        "Formato inválido no acervo (linha " + numeroLinha + "): " + linha);
                }

                String tipo = partes[0].trim();
                String patrimonio = partes[1].trim();
                String descricao = partes[2].trim();

                itens.add(criarItemPorTipo(tipo, patrimonio, descricao, numeroLinha));
            }
        }
        return itens;
    }

    private Item criarItemPorTipo(String tipo, String patrimonio, String descricao, int numeroLinha) {
        switch (tipo.toLowerCase()) {
            case "notebook":
                return new Notebook(patrimonio, descricao);
            case "projetor":
                return new Projetor(patrimonio, descricao);
            case "kit de componentes":
                return new KitDeComponentes(patrimonio, descricao);
            default:
                throw new IllegalArgumentException(
                    "Tipo de item desconhecido na linha " + numeroLinha + ": " + tipo);
        }
    }

    @Override
    public void salvarAcervo(List<Item> itens) throws IOException {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(caminhoAcervo, StandardCharsets.UTF_8))) {
            escritor.write("# tipo; patrimonio; descricao");
            escritor.newLine();
            for (Item item : itens) {
                escritor.write(item.getTipo() + ";" + item.getPatrimonio() + ";" + item.getDescricao());
                escritor.newLine();
            }
        }
    }

    @Override
    public ArrayList<Pessoa> carregarPessoas() throws IOException {
        ArrayList<Pessoa> pessoas = new ArrayList<>();
        File arquivo = new File(caminhoPessoas);
        if (!arquivo.exists()) {
            throw new IOException("Arquivo de pessoas não encontrado: " + caminhoPessoas);
        }

        try (BufferedReader leitor = new BufferedReader(new FileReader(arquivo, StandardCharsets.UTF_8))) {
            String linha;
            int numeroLinha = 0;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                String linhaLimpa = linha.trim();
                if (linhaLimpa.isEmpty() || linhaLimpa.startsWith("#")) {
                    continue;
                }

                String[] partes = linhaLimpa.split(";");
                if (partes.length != 2) {
                    throw new IllegalArgumentException(
                        "Formato inválido em pessoas (linha " + numeroLinha + "): " + linha);
                }

                pessoas.add(new Pessoa(partes[0].trim(), partes[1].trim()));
            }
        }
        return pessoas;
    }
}