public class Calculadora implements Calculavel{
    @Override
    public int adicionar(int primeiro, int segundo) {
        return primeiro + segundo;
    }

    @Override
    public int subtrair(int primeiro, int segundo) {
        return primeiro - segundo;
    }

    @Override
    public int multiplicar(int primeiro, int segundo) {
        return primeiro * segundo;
    }

    @Override
    public int dividir(int primeiro, int segundo) {
        if(segundo == 0) {
            throw new ArithmeticException("Não é possível dividir por zero");
        }
        return primeiro / segundo;
    }

    public int calcular(Operacao operacao, int primeiro, int segundo) {
        if(operacao == null) {
            throw new IllegalArgumentException("Operação inválida");
        }

        switch(operacao) {
            case ADICIONAR:
                return adicionar(primeiro, segundo);

            case SUBTRAIR:
                return subtrair(primeiro, segundo);

            case MULTIPLICAR:
                return multiplicar(primeiro, segundo);

            case DIVIDIR:
                return dividir(primeiro, segundo);

            default:
                throw new IllegalArgumentException("Operação inválida");
        }
    }
}
