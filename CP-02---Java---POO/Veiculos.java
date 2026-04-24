public abstract class Veiculos {
    private String placa;
    private double capacidade;

    public Veiculos(String placa, double capacidade) {
        this.placa = placa;
        this.capacidade = capacidade;
    }

    public String getPlaca() {
        return placa;
    }

    public double getCapacidade() {
        return capacidade;
    }
}