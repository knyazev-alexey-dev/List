import java.util.NoSuchElementException;

public class SimpleList {

    // Вложенный класс для узла списка
    private static class Node {
        int data;      // Значение узла
        Node next;     // Ссылка на следующий узел (или null)

        // Конструктор узла
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;  // Первый узел списка (начало)
    private int size;   // Количество элементов

    /**
     * Создаёт пустой список.
     */
    public SimpleList() {
        head = null;
        size = 0;
    }

    /**
     * Добавляет элемент в конец списка.
     */
    public void add(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            // Если список пустой — новый узел становится головой
            head = newNode;
        } else {
            // Иначе идём до последнего узла
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            // Привязываем новый узел в конец
            current.next = newNode;
        }
        size++;
    }

    /**
     * Возвращает элемент по индексу (от 0 до size-1).
     * @throws IndexOutOfBoundsException если индекс вне диапазона
     */
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс " + index + " вне диапазона [0, " + (size - 1) + "]");
        }

        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    /**
     * Удаляет элемент по индексу.
     * @return значение удалённого элемента
     * @throws IndexOutOfBoundsException если индекс вне диапазона
     */
    public int remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс " + index + " вне диапазона");
        }

        int removedValue;

        if (index == 0) {
            // Удаляем первый элемент
            removedValue = head.data;
            head = head.next;  // Новый head — следующий узел
        } else {
            // Находим узел перед удаляемым
            Node prev = head;
            for (int i = 0; i < index - 1; i++) {
                prev = prev.next;
            }

            removedValue = prev.next.data;
            prev.next = prev.next.next;  // Пропускаем удаляемый узел
        }

        size--;
        return removedValue;
    }

    /**
     * Возвращает количество элементов в списке.
     */
    public int size() {
        return size;
    }

    /**
     * Проверяет, пуст ли список.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Выводит все элементы списка через пробел.
     */
    @Override
    public String toString() {
        if (head == null) return "[]";

        StringBuilder sb = new StringBuilder();
        sb.append("[");

        Node current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(" ");
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Точка входа — пример использования списка.
     */
    public static void main(String[] args) {
        SimpleList list = new SimpleList();

        System.out.println("Создан пустой список: " + list);

        // Добавляем элементы
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("После добавления 10, 20, 30: " + list);

        // Проверяем размер
        System.out.println("Размер списка: " + list.size());

        // Получаем элемент по индексу
        System.out.println("Элемент с индексом 1: " + list.get(1));

        // Удаляем элемент
        int removed = list.remove(1);
        System.out.println("Удален элемент с индексом 1 (значение " + removed + ")");
        System.out.println("Теперь список: " + list);

        // Добавляем ещё
        list.add(40);
        System.out.println("Добавили 40: " + list);

        // Пробуем удалить первый элемент
        removed = list.remove(0);
        System.out.println("Удален первый элемент (значение " + removed + ")");
        System.out.println("Теперь список: " + list);

        // Проверяем, пуст ли
        System.out.println("Список пуст? " + list.isEmpty());
    }
}
