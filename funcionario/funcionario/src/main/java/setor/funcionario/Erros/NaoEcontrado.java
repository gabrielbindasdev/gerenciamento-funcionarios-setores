package setor.funcionario.Erros;

public class NaoEcontrado extends RuntimeException {
    public NaoEcontrado(String message) {
        super(message);
    }
}
