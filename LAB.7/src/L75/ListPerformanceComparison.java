package L75;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListPerformanceComparison {
    private static final int ELEMENT_COUNT = 100000; // Количество элементов для добавления

    public void compareLists() {
        // Сравнение ArrayList
        List<Integer> arrayList = new ArrayList<>();
        long startTime, endTime;

        // Вставка элементов в ArrayList
        startTime = System.nanoTime();
        for (int i = 0; i < ELEMENT_COUNT; i++) {
            arrayList.add(i);
        }
        endTime = System.nanoTime();
        System.out.println("Время вставки в ArrayList: " + (endTime - startTime) + " ns");

        // Удаление элементов из ArrayList
        startTime = System.nanoTime();
        for (int i = ELEMENT_COUNT - 1; i >= 0; i--) {
            arrayList.remove(i);
        }
        endTime = System.nanoTime();
        System.out.println("Время удаления из ArrayList: " + (endTime - startTime) + " ns");

        // Добавление элементов в середину ArrayList
        for (int i = 0; i < ELEMENT_COUNT; i++) {
            arrayList.add(i);
        }
        startTime = System.nanoTime();
        for (int i = 0; i < ELEMENT_COUNT; i++) {
            arrayList.add(ELEMENT_COUNT / 2, i);
        }
        endTime = System.nanoTime();
        System.out.println("Время добавления в середину ArrayList: " + (endTime - startTime) + " ns");

        // Поиск по образцу в ArrayList
        startTime = System.nanoTime();
        for (int i = 0; i < ELEMENT_COUNT; i++) {
            arrayList.contains(i);
        }
        endTime = System.nanoTime();
        System.out.println("Время поиска в ArrayList: " + (endTime - startTime) + " ns");

        // ---------------------------------------------------

        // Сравнение LinkedList
        List<Integer> linkedList = new LinkedList<>();

        // Вставка элементов в LinkedList
        startTime = System.nanoTime();
        for (int i = 0; i < ELEMENT_COUNT; i++) {
            linkedList.add(i);
        }
        endTime = System.nanoTime();
        System.out.println("Время вставки в LinkedList: " + (endTime - startTime) + " ns");

        // Удаление элементов из LinkedList
        startTime = System.nanoTime();
        for (int i = ELEMENT_COUNT - 1; i >= 0; i--) {
            linkedList.remove(i);
        }
        endTime = System.nanoTime();
        System.out.println("Время удаления из LinkedList: " + (endTime - startTime) + " ns");

        // Добавление элементов в середину LinkedList
        for (int i = 0; i < ELEMENT_COUNT; i++) {
            linkedList.add(i);
        }
        startTime = System.nanoTime();
        for (int i = 0; i < ELEMENT_COUNT; i++) {
            linkedList.add(ELEMENT_COUNT / 2, i);
        }
        endTime = System.nanoTime();
        System.out.println("Время добавления в середину LinkedList: " + (endTime - startTime) + " ns");

        // Поиск по образцу в LinkedList
        startTime = System.nanoTime();
        for (int i = 0; i < ELEMENT_COUNT; i++) {
            linkedList.contains(i);
        }
        endTime = System.nanoTime();
        System.out.println("Время поиска в LinkedList: " + (endTime - startTime) + " ns");
    }
}

