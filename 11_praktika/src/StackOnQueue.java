import java.util.LinkedList;
import java.util.Queue;

public class StackOnQueue<E> {
    private Queue<E> qArr = new LinkedList<E>();

    public void push(E nVar) {
        qArr.add(nVar);
    }

    public E pop() {
        return qArr.poll();
    }

    public E top() {
        return qArr.peek();
    }

    public boolean empty() {
        return qArr.isEmpty();
    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        for (E current : qArr) {
            result.append(current).append(" ");
        }
        return result.toString();
    }
}
