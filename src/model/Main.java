import model.Pessoa;
import util.QueueArray;
import util.ModelException;

public class  Main{
    public static void main(String[] args) {
        QueueArray fila = new QueueArray();

        try {
            Pessoa p1 = new Pessoa("12345678901", "João", 25);
            Pessoa p2 = new Pessoa("98765432100", "Maria", 30);
            Pessoa p3 = new Pessoa("11122233344", "Carlos", 40);


            fila.enqueue(p1);
            fila.enqueue(p2);
            fila.enqueue(p3);

            System.out.println("Primeiro da fila: " + fila.peek());

            System.out.println("Removendo: " + fila.dequeue());
            System.out.println("Agora o primeiro da fila: " + fila.peek());

            System.out.println("Tamanho da fila: " + fila.size());

        } catch (ModelException e) {
            System.out.println("Erro ao criar pessoa: " + e.getMessage());
        }
    }
}
