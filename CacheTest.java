public class CacheTest {
    public static void main(String[] args) {

        Cache<String> cache = new Cache<>(3);
        cache.add("Яблоко");
        cache.add("Банан");
        cache.add("Апельсин");

        System.out.println("Первый элемент: " + cache.getFirst());
        System.out.println("Последний элемент: " + cache.getLast());
        System.out.println("Элемент по индексу 1: " + cache.getItemByIndex(1));


        cache.add("Виноград");
        System.out.println("После добавления четвертого элемента:");
        System.out.println("Первый элемент: " + cache.getFirst());
        System.out.println("Последний элемент: " + cache.getLast());

        System.out.println("Существует 'Банан': " + cache.exists("Банан"));
        System.out.println("Существует 'Яблоко': " + cache.exists("Яблоко"));
        System.out.println("Существует 'Манго': " + cache.exists("Манго"));

        System.out.println("Удален 'Банан': " + cache.remove("Банан"));
        System.out.println("Удален 'Киви': " + cache.remove("Киви"));
        System.out.println("После удаления:");
        System.out.println("Первый элемент: " + cache.getFirst());
        System.out.println("Последний элемент: " + cache.getLast());

        System.out.println("\n=== Тестирование завершено ===");
    }
}
