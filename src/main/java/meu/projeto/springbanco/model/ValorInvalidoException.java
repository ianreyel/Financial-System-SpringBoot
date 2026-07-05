package meu.projeto.springbanco.model;

public class ValorInvalidoException extends Exception{
    public ValorInvalidoException(String mensagem){
        super(mensagem);
    }
}
