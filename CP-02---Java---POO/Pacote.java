public class Pacotes {
    private String codigos;
    private double peso;
    private String status;

    public Pacotes(String codigo, double peso, String status) {
        this.codigos = codigos;
        this.peso = peso;
        this.status = status;
    }

    public String getCodigo() {
        return codigos;
    }

    public double getPeso() {
        return peso;
    }

    public String getStatus() {
        return status;
    }

    public void atualizarStatus(String status) {
        this.status = status;
    }
}