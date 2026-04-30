import machine.TuringMachine;
import transictions.Transition;

public class Main {
    public static void main(String[] args) {

        System.out.println("Iniciando Simulador da Máquina de Turing");

        // Exemplo: Soma de 3 + 2
        // Entrada: 000100
        // Saída: 00000

        TuringMachine tm = new TuringMachine("q0", "q3", "000100");
        tm.addTransiction(new Transition(
                "q0",
                '0',
                "q0",
                '0',
                'R'
                ));

        tm.addTransiction(new Transition(
                "q0",
                '1',
                "q1",
                '0',
                'R'
                ));

        tm.addTransiction(new Transition(
                "q1",
                '0',
                "q1",
                '0',
                'R'
                ));

        tm.addTransiction(new Transition(
                "q1",
                'B',
                "q2",
                'B',
                'L'
                ));

        tm.addTransiction(new Transition(
                "q2",
                '0',
                "q3",
                'B',
                'R'
                ));

        tm.execute();

    }
}
