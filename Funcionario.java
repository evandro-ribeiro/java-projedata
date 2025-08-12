import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class Funcionario extends Pessoa {
    BigDecimal salario;
    String funcao;

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    public void aplicarAumento(BigDecimal percentual) {
        this.salario = this.salario.add(this.salario.multiply(percentual)).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("Nome: %s, Data Nascimento: %s, Salário: %,.2f, Função: %s",
                nome, dataNascimento.format(formatter), salario, funcao);
    }
}