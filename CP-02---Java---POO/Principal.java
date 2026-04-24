public class Principal {
    public static void main(String[] args) {

        Caminhao caminhoes = new caminhoes("ABC1234", 5000, 6);

        Motos motos = new Motos("XYZ5678", 100, true);

        Pacote pacote = new Pacote("BR999", 10.5, "Pendente");

        Rota rota1 = new Rota(pacote, caminhao);
        rota1.iniciarEntrega();

        Rota rota2 = new Rota(pacote, motos);
        rota2.iniciarEntrega();
    }
}