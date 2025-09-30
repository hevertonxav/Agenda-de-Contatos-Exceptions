package exceptions;

public class ContatoNaoExisteException extends RuntimeException{
    public ContatoNaoExisteException(String mensagem) {
        super(mensagem);
    }
}
