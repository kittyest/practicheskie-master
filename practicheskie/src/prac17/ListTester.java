package prac17;

import java.util.Scanner;

// 1.
class StudentNode {
    String name;
    int age;
    StudentNode next;
    StudentNode prev;

    // а.
    public void readFromConsole(Scanner scanner) {
        System.out.print("Введите имя студента: ");
        this.name = scanner.nextLine();
        System.out.print("Введите возраст студента: ");
        this.age = Integer.parseInt(scanner.nextLine());
    }

    // b.
    public void printToScreen() {
        System.out.println("Студент {Имя: '" + name + "', Возраст: " + age + "}");
    }
}

// 2.
class StudentLinkedList {
    private StudentNode head;
    private StudentNode tail;

    // a.
    public StudentLinkedList() {
        head = null;
        tail = null;
    }

    // f.
    public boolean isEmpty() {
        return head == null;
    }

    // b.
    public void addNode(Scanner scanner) {
        StudentNode newNode = new StudentNode();
        newNode.readFromConsole(scanner);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        System.out.println("-> Запись успешно добавлена в картотеку!");
    }

    // c.
    public void removeNode(String targetName) {
        if (isEmpty()) {
            System.out.println("Список пуст, удалять нечего!");
            return;
        }

        StudentNode current = head;
        while (current != null) {
            if (current.name.equalsIgnoreCase(targetName)) {
                if (current == head) {
                    head = current.next;
                    if (head != null) head.prev = null;
                } else if (current == tail) {
                    tail = current.prev;
                    if (tail != null) tail.next = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }
                if (head == null) tail = null;
                System.out.println("-> Студент '" + targetName + "' удален из картотеки.");
                return;
            }
            current = current.next;
        }
        System.out.println("-> Студент с именем '" + targetName + "' не найден.");
    }

    // d.
    public void displayList() {
        if (isEmpty()) {
            System.out.println("Картотека пуста.");
            return;
        }
        System.out.println("--- Содержимое картотеки ---");
        StudentNode current = head;
        int index = 1;
        while (current != null) {
            System.out.print(index + ". ");
            current.printToScreen();
            current = current.next;
            index++;
        }
    }

    // e.
    public void clearList() {
        head = null;
        tail = null;
        System.out.println("-> Картотека полностью очищена.");
    }
}

// 3.
public class ListTester {
    public static void main(String[] args) {
        StudentLinkedList list = new StudentLinkedList();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== МЕНЮ КАРТОТЕКИ (СВЯЗНЫЙ СПИСОК) ===");
            System.out.println("1. Добавить студента");
            System.out.println("2. Удалить студента по имени");
            System.out.println("3. Показать всех студентов");
            System.out.println("4. Проверить, пуст ли список (isEmpty)");
            System.out.println("5. Очистить список");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    list.addNode(scanner);
                    break;
                case "2":
                    System.out.print("Введите имя для удаления: ");
                    String name = scanner.nextLine();
                    list.removeNode(name);
                    break;
                case "3":
                    list.displayList();
                    break;
                case "4":
                    System.out.println("Список пуст? -> " + (list.isEmpty() ? "Да (пуст)" : "Нет (есть записи)"));
                    break;
                case "5":
                    list.clearList();
                    break;
                case "0":
                    System.out.println("Выход из программы.");
                    return;
                default:
                    System.out.println("Неверный пункт меню, попробуйте снова.");
            }
        }
    }
}

