public class Motos extends Veiculo {
    private boolean bau;

    public Motos(String placas, double capacidadeTotal, boolean bau) {
        super(placas, capacidadeTotal);
        this.bau = bau;
    }

    public boolean temBau() {
        return bau;
    }

    @Override
    public String toString() {
        return "Motos{" +
                "placas='" + getPlaca() + '\'' +
                ", capacidadeTotal=" + getCapacidade() +
                ", bau=" + bau +
                '}';
    }
}