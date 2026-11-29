package modelo;

	public abstract class Item {
	    private String patrimonio;
	    private String descricao;
	    private boolean disponivel;
	    private RegraDeMulta regraDeMulta;

	    public Item(String patrimonio, String descricao, RegraDeMulta regraDeMulta) {
	        setPatrimonio(patrimonio);
	        setDescricao(descricao);
	        if (regraDeMulta == null) {
	            throw new IllegalArgumentException("A regra de multa não pode ser nula.");
	        }
	        this.regraDeMulta = regraDeMulta;
	        this.disponivel = true;
	    }

	    public abstract int getPrazoDias();

	    public abstract String getTipo();

	    public double calcularMulta(int diasAtraso) {
	        return regraDeMulta.calcularMulta(diasAtraso);
	    }

	    public void marcarComoEmprestado() {
	        this.disponivel = false;
	    }

	    public void marcarComoDisponivel() {
	        this.disponivel = true;
	    }

	    public String getPatrimonio() {
	        return patrimonio;
	    }

	    public void setPatrimonio(String patrimonio) {
	        if (patrimonio == null || patrimonio.isBlank()) {
	            throw new IllegalArgumentException("Patrimônio inválido.");
	        }
	        this.patrimonio = patrimonio.trim();
	    }

	    public String getDescricao() {
	        return descricao;
	    }

	    public void setDescricao(String descricao) {
	        if (descricao == null || descricao.isBlank()) {
	            throw new IllegalArgumentException("Descrição inválida.");
	        }
	        this.descricao = descricao.trim();
	    }

	    public boolean isDisponivel() {
	        return disponivel;
	    }

	    @Override
	    public String toString() {
	        String situacao = disponivel ? "disponivel" : "emprestado";
	        return getTipo() + " " + patrimonio + " - " + descricao + " (" + situacao + ")";
	    }
	}
