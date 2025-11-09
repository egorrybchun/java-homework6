import java.util.LinkedList;

public class Cache<T> {
    private int maxSize;
    private LinkedList<T> items;

    public Cache(int maxSize) {
        this.maxSize = maxSize;
        this.items = new LinkedList<>();
    }
}
