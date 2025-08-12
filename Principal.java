import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Principal {
    public static void main(String[] args) {
        // 3.1 - Inserir todos os funcionários
        List<Funcionario> funcionarios = new ArrayList<>(Arrays.asList(
                new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"),
                new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"),
                new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"),
                new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"),
                new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"),
                new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"),
                new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"),
                new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"),
                new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"),
                new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente")));

        // 3.2 - Remover o funcionário “João” da lista.
        funcionarios.removeIf(funcionario -> funcionario.nome.equals("João"));

        // 3.3 – Imprimir todos os funcionários com todas suas informações
        System.out.println("\nFUNCIONÁRIOS: \n");
        funcionarios.forEach(System.out::println);

        // 3.4 – Aplicar aumento de 10% de salário e atualizar a lista
        funcionarios.forEach(funcionario -> funcionario.aplicarAumento(new BigDecimal("0.10")));

        // 3.5 – Agrupar os funcionários por função em um MAP
        Map<String, List<Funcionario>> agrupadosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(func -> func.funcao));

        // 3.6 – Imprimir funcionários agrupados por função
        System.out.println("\nFUNCIONÁRIOS AGRUPADOS POR FUNÇÃO: ");
        agrupadosPorFuncao.forEach((funcao, lista) -> {
            System.out.println("\nFunção: " + funcao.toUpperCase());
            lista.forEach(System.out::println);
        });

        // 3.8 – Imprimir funcionários que fazem aniversário no mês 10 e 12
        System.out.println("\nFUNCIONÁRIOS QUE FAZEM ANIVERSÁRIO NOS MESES 10 E 12: \n");
        funcionarios.stream()
                .filter(f -> f.dataNascimento.getMonthValue() == 10 || f.dataNascimento.getMonthValue() == 12)
                .forEach(System.out::println);

        // 3.9 – Imprimir nome e idade do funcionário com maior idade
        Funcionario maisVelho = Collections.min(funcionarios, Comparator.comparing(f -> f.dataNascimento));
        System.out.println("\nFUNCIONÁRIO COM MAIOR IDADE: " + maisVelho.nome + ", Idade: " +
                (LocalDate.now().getYear() - maisVelho.dataNascimento.getYear()) + " anos");

        // 3.10 – Imprimir os funcionários em ordem alfabética
        System.out.println("\nLISTA DE FUNCIONÁRIO EM ORDEM ALFABÉTICA: \n");
        funcionarios.sort(Comparator.comparing(f -> f.nome));
        funcionarios.forEach(System.out::println);

        // 3.11 – Imprimir o total dos salários dos funcionários
        BigDecimal totalSalarios = funcionarios.stream().map(f -> f.salario).reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.printf("\nTOTAL DOS SALÁRIOS: %,.2f\n", totalSalarios);

        // 3.12 – Imprimir quantos salários mínimos ganha cada funcionário
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        System.out.println("\nPROPORÇÃO DE SALÁRIOS MÍNIMOS DE CADA FUNCIONÁRIO: \n");
        funcionarios.forEach(f -> System.out.printf("%s ganha %.2f salários mínimos\n",
                f.nome, f.salario.divide(salarioMinimo, 2, RoundingMode.HALF_UP)));
    }
}
