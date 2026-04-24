public class Caminhao extends Veiculo {
    private int eixosDoveiculo;

    public Caminhao(String placaDoveiculo, double capacidade, int eixosDoveiculo) {
        super(placaDoveiculo, capacidade);
        this.eixosDoveiculo = eixosDoveiculo;
    }

    public int getEixosDoveiculo() {
        return eixosDoveiculo;ss
    }

    @Override
    public String toString() {
        return "Caminhao{" +
                "placaDoveiculo='" + getPlacaDoveiculo() + '\'' +
                ", capacidade=" + getCapacidade() +
                ", eixosDoveiculo=" + eixosDoveiculo +
                '}';
    }
}