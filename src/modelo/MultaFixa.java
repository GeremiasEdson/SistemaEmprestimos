package modelo;

public class MultaFixa implements RegraDeMulta {
    private double valorPorDia;

    public MultaFixa(double valorPorDia) {
        if (valorPorDia < 0) {
            throw new IllegalArgumentException("Valor da multa não pode ser negativo.");
        }
        this.valorPorDia = valorPorDia;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        if (diasAtraso <= 0) {
            return 0.0;
        }
        return diasAtraso * valorPorDia;
    }
}