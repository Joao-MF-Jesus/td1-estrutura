package util;

public class QueueArray {
    private Object[] arrayInterno;
    private int numElementos;
    private final static int TAMANHO_INICIAL = 3;
    private final static int FATOR_CRESCIMENTO = 5;

    public QueueArray() {
        this.arrayInterno = new Object[TAMANHO_INICIAL];
        this.numElementos = 0;
    }

    private void verificarNecessidadeDeCrescimento() {
        if (numElementos == arrayInterno.length) {
            Object[] novoArray = new Object[arrayInterno.length + FATOR_CRESCIMENTO];
            for (int i = 0; i < arrayInterno.length; i++)
                novoArray[i] = arrayInterno[i];
            arrayInterno = novoArray;
        }
    }

    public void enqueue(Object elemento) {
        verificarNecessidadeDeCrescimento();
        arrayInterno[numElementos] = elemento;
        numElementos++;
    }

    public Object dequeue() {
        if (numElementos == 0)
            return null;

        Object elemento = arrayInterno[0];
        for (int i = 0; i < numElementos - 1; i++)
            arrayInterno[i] = arrayInterno[i + 1];
        arrayInterno[numElementos - 1] = null;
        numElementos--;
        return elemento;
    }

    public Object peek() {
        if (numElementos == 0)
            return null;
        return arrayInterno[0];
    }

    public int size() {
        return numElementos;
    }
}
