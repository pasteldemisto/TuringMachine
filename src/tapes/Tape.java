package tapes;

import java.util.*;

public class Tape {

    private List<Character> celulas = new ArrayList<>();
    private int pointer = 0;
    private final char BRANCO = 'B';

    public Tape(String input) {
        this.celulas.add(BRANCO);

        for (char c : input.toCharArray()){
            celulas.add(c);
        }

        this.celulas.add(BRANCO);
        pointer = 1;
    }

    public char read(){
        return celulas.get(pointer);
    }

    public void write(char symbol){
        celulas.set(pointer, symbol);
    }

    public void move(char direction){
        if ( direction == 'R'){
            pointer++;
            if (pointer >= celulas.size()){
                celulas.add(BRANCO);
            }
        }
        else if (direction == 'L') {
            pointer--;
            if (pointer < 0){
                celulas.addFirst(BRANCO);
            }
        }
    }

    public String content(){
        StringBuilder sb = new StringBuilder();
        for(Character c: celulas){
            sb.append(c);
        }
        return sb.toString();
    }

    public int getPointer(){
        return this.pointer;
    }

}
