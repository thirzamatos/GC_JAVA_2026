public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente(1000.00);
        ContaPoupanca poupanca = new ContaPoupanca(1000.00);
        SeguroDeVida seguro = new SeguroDeVida();
        GerenciadorDeImpostoDeRenda gerenciador = new GerenciadorDeImpostoDeRenda();

        gerenciador.adicionar(corrente);
        gerenciador.adicionar(seguro);

        System.out.printf("Tributo da conta corrente: R$ %.2f%n", corrente.calculaTributos());
        System.out.printf("Tributo da conta poupança: R$ %.2f%n", 0.00);
        System.out.printf("Saldo da conta poupança: R$ %.2f%n", seguro.calculaTributos());
        System.out.printf("Tributo do seguro: R$ %.2f%n", seguro.calculaTributos());
        System.out.printf("Total: R$ %.2f%n", gerenciador.obterTotal());
    }
}