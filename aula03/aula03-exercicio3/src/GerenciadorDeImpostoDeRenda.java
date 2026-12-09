public class GerenciadorDeImpostoDeRenda {
    private double total;

    public void adicionar(Tributavel tributavel) {
        if(tributavel == null)
            throw new IllegalArgumentException("Objeto inválido");

        total += tributavel.calculaTributos();
    }

    public double obterTotal() {
        return total;
    }
}
