package persistencia;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import modelo.Item;
import modelo.Pessoa;

public interface RepositorioDados {
    ArrayList<Item> carregarAcervo() throws IOException;
    void salvarAcervo(List<Item> itens) throws IOException;
    ArrayList<Pessoa> carregarPessoas() throws IOException;
}