import java.util.LinkedList;

public class Cache<T> {
    private int maxSize;
    private LinkedList<T> items;

    public Cache(int maxSize) {
        this.maxSize = maxSize;
        this.items = new LinkedList<>();
    }
    public void add(T item) {
        items.addFirst(item);

        if (items.size() > maxSize) {
            items.removeLast();
        }
    }
    public boolean remove(T item) {
        return items.remove(item);
    }
    public boolean exists(T item) {
        return items.contains(item);
    }
    public T getFirst() {
        return items.isEmpty() ? null : items.getFirst();
    }
    public T getLast() {
        return items.isEmpty() ? null : items.getLast();
    }
    public T getItemByIndex(int index) {
        if (index < 0 || index >= items.size()) {
            return null;
        }
        return items.get(index);
    }
}
