import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        // Создаем стек
        Stack<Integer> stack = new Stack<>();

        // Добавляем элементы в стек
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Стек после добавления элементов: " + stack);

        // Извлекаем верхний элемент из стека
        int topElement = stack.pop();
        System.out.println("Извлеченный элемент: " + topElement);
        System.out.println("Стек после извлечения элемента: " + stack);

        // Посмотреть верхний элемент без удаления
        int peekElement = stack.peek();
        System.out.println("Верхний элемент стека: " + peekElement);
        
        // Проверка, пуст ли стек
        boolean isEmpty = stack.isEmpty();
        System.out.println("Стек пуст? " + isEmpty);

        // Получаем размер стека
        int size = stack.size();
        System.out.println("Размер стека: " + size);
    }
}
