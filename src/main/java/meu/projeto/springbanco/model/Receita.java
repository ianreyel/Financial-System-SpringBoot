package meu.projeto.springbanco.model;


import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("RECEITA")
public class Receita extends Transacao implements Tributavel {
    public Receita() { super(); }

    public Receita(String descricao, double valor, String data) {
        this.setDescricao(descricao);
        this.setValor(valor);
        this.setData(data);
    }

    @Override
    public double calcularImposto() {
        return getValor() * 0.1;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println(" \n Informações da meu.projeto.springbanco.model.Receita " +
                "\n Descrição: " + getDescricao() +
                "\n valor: " + getValor() +
                "\n data: " + getData() +
                "\n total de Imposto: " + calcularImposto());
    }
}
