import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ContaBancaria {
    private String nome;
    private String cpf;
    private String identificadorConta;
    private String banco;
    private String endereco;
    private double saldo;
    private LocalTime horarioAtual;
    private boolean contaFechada;

    private final List<String> historicoTransacoes;
    private double taxaManutencaoMensal;
    private YearMonth ultimoMesComTaxa;
    private YearMonth ultimoMesComJuros;

    private static final DateTimeFormatter FORMATO_DATA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public ContaBancaria(String nome, String cpf, String identificadorConta, String banco, String endereco, double saldoInicial, LocalTime horarioAtual) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser vazio");
        }

        if (!cpfValido(cpf)) {
            throw new IllegalArgumentException("CPF inválido");
        }

        if (identificadorConta == null || identificadorConta.isBlank()) {
            throw new IllegalArgumentException("O identificador da conta é obrigatório");
        }

        if (banco == null || banco.isBlank()) {
            throw new IllegalArgumentException("O banco é obrigatório");
        }

        if (saldoInicial < 0) {
            throw new IllegalArgumentException("O saldo inicial não pode ser negativo");
        }

        this.nome = nome;
        this.cpf = cpf;
        this.identificadorConta = identificadorConta;
        this.banco = banco;
        this.endereco = endereco;
        this.saldo = saldoInicial;
        this.horarioAtual = horarioAtual == null ? LocalTime.now() : horarioAtual;
        this.contaFechada = false;
        this.historicoTransacoes = new ArrayList<>();
        this.taxaManutencaoMensal = 0.0;

        registrar("Conta criada com saldo inicial de R$" + dinheiro(saldoInicial));
    }

    public void saque(double valor) {
        if(!podeOperar()) {
            return;
        }

        if(valor <= 0) {
            System.out.println("O valor do saque deve ser positivo");
            return;
        }

        if(valor > saldo) {
            System.out.println("Saque negado, saldo insuficiente");
            return;
        }

        saldo -= valor;
        registrar("Saque de R$" + dinheiro(valor));
        System.out.println("Saque realizado com sucesso");
    }

    public void deposito(double valor) {
        if(!podeOperar()) {
            return;
        }

        if(valor <= 0) {
            System.out.println("O valor do depósito deve ser positivo");
            return;
        }

        saldo += valor;
        registrar("Depósito de R$" + dinheiro(valor));
        System.out.println("Depósito realizado com sucesso");
    }

    public void pix(double valor) {
        if(!podeOperar()) {
            return;
        }

        if(valor <= 0) {
            System.out.println("O valor do PIX deve ser positivo");
            return;
        }

        if(valor > saldo) {
            System.out.println("PIX negado, saldo insuficiente");
            return;
        }

        saldo -= valor;
        registrar("PIX enviado no valor de R$" + dinheiro(valor));
        System.out.println("PIX realizado com sucesso");
    }

    public void transferencia(ContaBancaria destino, double valor) {
        if(!podeOperar()) {
            return;
        }

        if(destino == null || destino == this) {
            System.out.println("A conta de destino é inválida");
            return;
        }

        if(destino.contaFechada) {
            System.out.println("A conta de destino está fechada");
            return;
        }

        if(valor <= 0) {
            System.out.println("O valor da transferência deve ser positivo");
            return;
        }

        if(horarioAtual.isBefore(LocalTime.of(8, 0)) || !horarioAtual.isBefore(LocalTime.of(19, 0))) {
            System.out.println("Transferência negada. O horário permitido é das 08h às 19h");
            return;
        }

        if(valor > saldo) {
            System.out.println("Transferência negada, saldo insuficiente");
            return;
        }

        saldo -= valor;
        destino.saldo += valor;

        registrar("Tranferência enviada para a conta " + destino.identificadorConta + "no valor de R$" + dinheiro(valor));
        destino.registrar("Transferência recebida na conta " + identificadorConta + "no valor de R$" + dinheiro(valor));

        System.out.println("Transferência realizada com sucesso");
    }

    public void verificarSaldo() {
        System.out.println("Saldo atual: R$" + dinheiro(saldo));
    }

    public void verificarHorario() {
        System.out.println("Horário atual: " + horarioAtual);
    }

    public void verificarInformacoes() {
        System.out.println("INFORMAÇÕES DA CONTA");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Conta: " + identificadorConta);
        System.out.println("Banco: " + banco);
        System.out.println("Endereço: " + endereco);
        System.out.println("Saldo: " + dinheiro(saldo));
        System.out.println("Horário atual: " + horarioAtual);
        System.out.println("Status: " + (contaFechada ? "Fechada" : "Ativa"));
    }

    public void exibirHistorico() {
        System.out.println("HISTÓRICO DE TRANSAÇÕES");

        if(historicoTransacoes.isEmpty()) {
            System.out.println("Nenhuma transação registrada");
            return;
        }

        for (String transacao : historicoTransacoes) {
            System.out.println(transacao);
        }
    }

    public void alterarEndereco(String novoEndereco) {
        if(!podeOperar()) {
            return;
        }

        if(novoEndereco == null || novoEndereco.isBlank()) {
            System.out.println("O novo endereço não pode ser vazio");
            return;
        }

        endereco = novoEndereco;
        registrar("Endereço alterado para: " + novoEndereco);
        System.out.println("Endereço alterado com sucesso");
    }

    public void definirTaxaManutencaoMensal(double taxa) {
        if(taxa < 0) {
            throw new IllegalArgumentException("A taxa não pode ser negativa");
        }

        taxaManutencaoMensal = taxa;
    }

    public void aplicarTaxaManutencao(LocalDate data) {
        if(!podeOperar()) {
            return;
        }

        if(data == null || data.getDayOfMonth() != 1) {
            System.out.println("A taxa só pode ser aplicada no primeiro dia do mês");
            return;
        }

        YearMonth mes = YearMonth.from(data);

        if(mes.equals(ultimoMesComTaxa)) {
            System.out.println("A taxa deste mês já foi aplicada");
            return;
        }

        if(taxaManutencaoMensal > saldo) {
            System.out.println("Taxa não aplicada, saldo insuficiente");
            return;
        }

        saldo -= taxaManutencaoMensal;
        ultimoMesComTaxa = mes;
        registrar("Taxa de manutenção de R$" + dinheiro(taxaManutencaoMensal));
        System.out.println("Taxa de manutenção aplicada");
    }

    public void calcularJuros(double taxa) {
        if(!podeOperar()) {
            return;
        }

        if(taxa < 0) {
            System.out.println("A taxa de juros não pode ser negativa");
            return;
        }

        double juros = saldo * taxa / 100;
        saldo += juros;
        ultimoMesComJuros = YearMonth.now();

        registrar("Juros de " + taxa + "% adicionados: R$" + dinheiro(juros));
        System.out.println("Juros adicionados ao saldo");
    }

    public void aplicarJurosMensal(double taxa, YearMonth mes) {
        if(!podeOperar()) {
            return;
        }

        if(mes == null || mes.equals(ultimoMesComJuros)) {
            System.out.println("Os juros deste mês já foram aplicados");
            return;
        }

        double juros = saldo * taxa /100;
        saldo += juros;
        ultimoMesComJuros = mes;
        registrar("Juros mensais de " + taxa + "%: R$" + dinheiro(juros));
    }

    public void fecharConta() {
        if(contaFechada) {
            System.out.println("A conta já está fechada");
            return;
        }

        double saldoAntesDeFechar = saldo;
        saldo = 0;
        contaFechada = true;
        registrar("Conta fechada. Saldo zerado: R$" + dinheiro(saldoAntesDeFechar));
        System.out.println("Conta encerrada com sucesso");
    }

    public void atualizarHorario(LocalTime novoHorario) {
        if(novoHorario == null) {
            throw new IllegalArgumentException(("O horário não pode ser nulo"));
        }

        horarioAtual = novoHorario;
    }

    public static boolean cpfValido(String cpf) {
        if(cpf == null) {
            return false;
        }

        String numeros = somenteDigitos(cpf);

        if(numeros.length() != 11 || numeros.chars().distinct().count() == 1) {
            return false;
        }

        int primeiroDigito = calcularDigitoCpf(numeros, 9);
        int segundoDigito = calcularDigitoCpf(numeros, 10);

        return primeiroDigito == Character.getNumericValue(numeros.charAt(9)) && segundoDigito == Character.getNumericValue(numeros.charAt(10));
    }

    private static int calcularDigitoCpf(String cpf, int quantidade) {
        int soma = 0;
        int peso = quantidade + 1;

        for(int indice = 0; indice < quantidade; indice++) {
            soma += Character.getNumericValue(cpf.charAt(indice)) * peso;
            peso--;
        }

        int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }

    private static String somenteDigitos(String texto) {
        return texto == null ? "" : texto.replaceAll("\\D", "");
    }

    private boolean podeOperar() {
        if(contaFechada) {
            System.out.println("Operação negada, a conta está fechada");
            return false;
        }
        return true;
    }

    private void registrar(String descricao) {
        historicoTransacoes.add(LocalDateTime.now().format(FORMATO_DATA_HORA) + " - " + descricao);
    }

    private static String dinheiro(double valor) {
        return String.format("%.2f", valor);
    }
}
