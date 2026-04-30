package transictions;

public class Transition {

    private String estadoAtual;
    private char simboloLido;
    private String novoEstado;
    private char simboloEscrito;
    private char movement;

    public Transition(String estadoAtual, char simboloLido, String novoEstado, char simboloEscrito, char movement) {
        this.estadoAtual = estadoAtual;
        this.simboloLido = simboloLido;
        this.novoEstado = novoEstado;
        this.simboloEscrito = simboloEscrito;
        this.movement = movement;
    }

    public String getEstadoAtual() {
        return estadoAtual;
    }

    public char getSimboloLido() {
        return simboloLido;
    }

    public String getNovoEstado() {
        return novoEstado;
    }

    public char getSimboloEscrito() {
        return simboloEscrito;
    }

    public char getMovement() {
        return movement;
    }
}
