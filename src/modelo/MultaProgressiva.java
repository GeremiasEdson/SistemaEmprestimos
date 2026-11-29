package modelo;

public class MultaProgressiva implements RegraDeMulta {
    private double valorPrimeiroDia;
    private double acrescimoPorDia;

    public MultaProgressiva(double valorPrimeiroDia, double acrescimoPorDia) {
        if (valorPrimeiroDia < 0 || acrescimoPorDia < 0) {
            throw new IllegalArgumentException("Valores de multa não podem ser negativos.");
        }
        this.valorPrimeiroDia = valorPrimeiroDia;
        this.acrescimoPorDia = acrescimoPorDia;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        if (diasAtraso <= 0) {
            return 0.0;
        }
        double total = 0.0;
        for (int dia = 0; dia < diasAtraso; dia++) {
            total += valorPrimeiroDia + (dia * acrescimoPorDia);
        }
        return total;
    }
}