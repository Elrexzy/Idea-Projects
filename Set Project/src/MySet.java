import java.util.ArrayList;

public class MySet<T> {

    private ArrayList<T> elements = new ArrayList<>();

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public int size() {
        return elements.size();
    }

    public boolean add(T element) {
        if (elements.contains(element)) {
            return false;
        }

        elements.add(element);
        return true;
    }

    public boolean contains(T element) {
        return elements.contains(element);
    }

    public boolean remove(T element) {
        return elements.remove(element);
    }

    public void clear() {
        elements.clear();
    }
}