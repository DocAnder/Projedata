package dominio;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Funcionario extends Pessoa {

    private BigDecimal salario;
    private String funcao;

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        this.setNome(nome);
        this.setDataNascimento(dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }
    public BigDecimal getSalario(){
        return this.salario;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }
    public String getFuncao(){
        return this.funcao;
    }



}
