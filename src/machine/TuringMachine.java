package machine;

import tapes.Tape;
import transictions.Transition;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TuringMachine {

    private String estadoAtual;
    private String estadoFinal;
    private Tape tape;
    private List<Transition> transictions = new ArrayList<>();

    public TuringMachine(String estadoAtual, String estadoFinal, String input) {
        this.estadoAtual = estadoAtual;
        this.estadoFinal = estadoFinal;
        this.tape = new Tape(input);
    }

    public void addTransiction(Transition transiction){
        transictions.add(transiction);
    }

    public void execute(){
        int passo = 0;
        while(!estadoAtual.equals(estadoFinal)){
            char symbol = tape.read();

            Optional<Transition> transicaoEncontrada = transictions.stream()
                    .filter(t -> t.getEstadoAtual().equals(estadoAtual)
                    && t.getSimboloLido() == symbol)
                    .findFirst();

            if (transicaoEncontrada.isEmpty()){
                System.out.println("Maquina parou sem transição válida");
                break;
            }

            Transition t = transicaoEncontrada.get();
            System.out.println("Passo: " + passo);
            System.out.println("Estado atual: " + estadoAtual);
            System.out.println("Símbolo lido: " + symbol);
            System.out.println("Fita: " + tape.content());
            System.out.println("Cabeçote: " + tape.getPointer());
            System.out.println("----------------------------------------");

            tape.write(t.getSimboloEscrito());
            tape.move(t.getMovement());
            estadoAtual = t.getNovoEstado();
            passo++;
        }

        System.out.println("Maquina Finalizada! :D");
        System.out.println("Estado Final: " + estadoFinal);
        System.out.println("Fita final: " + tape.content());

    }


}
