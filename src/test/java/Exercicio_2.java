import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;
import static org.example.Exercicio_2.multiplyByTwo;

public class Exercicio_2 {
    @Property
    boolean resultadoEhSempreMaiorOuIgualMesmoNumero(@ForAll @IntRange(min = 0, max = 100_000) int numero) {
        int resultado = multiplyByTwo(numero);

        return resultado > 0 || resultado == numero;
    }

    @Property
    boolean seArgumentoForParResultadoDeveSerPar(@ForAll("numerosPares") int numerosPares) {
        int resultado = multiplyByTwo(numerosPares);

        return resultado % 2 == 0;
    }

    @Provide("numerosPares")
    Arbitrary<Integer> gerarNumerosPares() {
        return Arbitraries.integers().greaterOrEqual(2).filter(i -> i % 2 == 0);
    }


}