import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria(
                "Ana Silva",
                "529.982.247-25",
                "001",
                "Banco Java",
                "Rua Tomaz Flores, 100",
                5000.00,
                LocalTime.of(10, 30)
        );

        ContaBancaria conta2 = new ContaBancaria(
                "Bruno Souza",
                "111.444.777.35",
                "002",
                "Banco Java",
                "Rua Antão de Farias, 200",
                1000.00,
                LocalTime.of(10, 30)
        );

        conta1.verificarInformacoes();
        conta1.deposito(500.00);
        conta1.saque(200.00);
        conta1.pix(100.00);
        conta1.transferencia(conta2, 1000.00);
        conta1.alterarEndereco("Rua Nova, 50");
        conta1.verificarSaldo();
        conta1.verificarHorario();

        conta1.definirTaxaManutencaoMensal(25.00);
        conta1.aplicarTaxaManutencao(LocalDate.of(2026, 12, 1));
        conta1.aplicarJurosMensal(1.0, YearMonth.of(2026, 12));
        conta1.exibirHistorico();

        conta1.fecharConta();
        conta1.deposito(100.00);
    }
}