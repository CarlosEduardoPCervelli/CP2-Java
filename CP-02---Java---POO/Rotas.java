public class Rotas {
    private Pacote pacote;
    private Veiculo veiculo;

    public Rotas(Pacote pacote, Veiculo veiculo) {
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public void iniciarEntrega() {
        System.out.println("Levando pacote " + pacote.getCodigo() +
                " no veículo " + veiculo.getPlaca());
    }
}