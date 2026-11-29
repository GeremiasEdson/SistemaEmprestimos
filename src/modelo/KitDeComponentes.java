package modelo;

public class KitDeComponentes extends Item {
    private static final int PRAZO_DIAS = 15;

    public KitDeComponentes(String patrimonio, String descricao) {
        super(patrimonio, descricao, new IsencaoMulta());
    }

    @Override
    public int getPrazoDias() {
        return PRAZO_DIAS;
    }

    @Override
    public String getTipo() {
        return "Kit de componentes";
    }
}