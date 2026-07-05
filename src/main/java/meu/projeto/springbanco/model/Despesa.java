package meu.projeto.springbanco.model;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("DESPESA")
public class Despesa extends Transacao {

    public Despesa() { super(); }
    public Despesa(String descricao, double valor, String data) {
        this.setDescricao(descricao);
        this.setValor(valor);
        this.setData(data);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("\n Informações da meu.projeto.springbanco.model.Despesa " +
                "\n Descrição: " + getDescricao() +
                "\n valor: -" + getValor() +
                "\n data: " + getData() );
    }
}
