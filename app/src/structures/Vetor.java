package structures;

import java.util.Arrays;

public class Vetor {

    private String[] elements;
    private int size;

    public Vetor(final int capacidade) {
        this.elements = new String[capacidade];
        this.size = 0;
    }

    public boolean add(final String item) throws Exception {
        increaseCapacity();
        if (size < elements.length) {
            elements[size] = item;
            size++;
            return true;
        }
        return false;
    }

    public String get(int index) {
        return elements[index];
    }

    private void increaseCapacity() {
        if (size == elements.length) {
            String[] elementosNovos = new String[elements.length * 2];
            for (int i = 0; i < elements.length; i++) {
                elementosNovos[i] = elements[i];
            }
            elements = elementosNovos;
        }
    }

    @Override
    public String toString() {
        return "structures.Vetor{" +
                "elementos=" + Arrays.toString(elements) +
                ", length=" + size +
                '}';
    }
}
