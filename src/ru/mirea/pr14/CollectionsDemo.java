package ru.mirea.pr14;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CollectionsDemo {
    private static void demonstrateList(List<String> cities) {
        cities.addAll(List.of("Москва", "Казань", "Омск", "Пермь"));
        cities.add(1, "Тула");
        System.out.println("После вставки: " + cities);
        System.out.println("Элемент с индексом 2: " + cities.get(2));
        cities.set(2, "Самара");
        cities.remove("Москва");
        cities.remove(1);
        System.out.println("После замены и удалений: " + cities);
        System.out.println("Позиция Омска: " + cities.indexOf("Омск") + ", размер: " + cities.size());
    }

    public static void main(String[] args) {
        System.out.println("ArrayList");
        demonstrateList(new ArrayList<>());

        System.out.println("\nLinkedList");
        LinkedList<String> queue = new LinkedList<>();
        queue.offerLast("Ирина");
        queue.offerLast("Олег");
        queue.offerFirst("Антон");
        System.out.println("Очередь: " + queue);
        System.out.println("Первым обслужен: " + queue.pollFirst());
        System.out.println("Последним вышел: " + queue.pollLast());
        System.out.println("Остались в очереди: " + queue);

        System.out.println("\nСобственная коллекция MyArrayList");
        demonstrateList(new MyArrayList<>());
    }
}
