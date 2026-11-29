package modelo;

public class Notebook extends Item {
    private static final int PRAZO_DIAS = 7;

    public Notebook(String patrimonio, String descricao) {
        super(patrimonio, descricao, new MultaFixa(5.0));
    }

    @Override
    public int getPrazoDias() {
        return PRAZO_DIAS;
    }

    @Override
    public String getTipo() {
        return "Notebook";
    }
}