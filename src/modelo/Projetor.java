package modelo;

public class Projetor extends Item {
    private static final int PRAZO_DIAS = 2;

    public Projetor(String patrimonio, String descricao) {
        super(patrimonio, descricao, new MultaProgressiva(10.0, 5.0));
    }

    @Override
    public int getPrazoDias() {
        return PRAZO_DIAS;
    }

    @Override
    public String getTipo() {
        return "Projetor";
    }
}