package modelo;

public class Pessoa {
    private String matricula;
    private String nome;

    public Pessoa(String matricula, String nome) {
        setMatricula(matricula);
        setNome(nome);
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("Matrícula inválida.");
        }
        this.matricula = matricula.trim();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido.");
        }
        this.nome = nome.trim();
    }

    @Override
    public String toString() {
        return nome + " (" + matricula + ")";
    }
}