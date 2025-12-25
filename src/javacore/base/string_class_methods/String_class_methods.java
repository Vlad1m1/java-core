package javacore.base.string_class_methods;

public class String_class_methods {
    public static void main(String[] args) {
        System.out.println("Методы класса  String: ");

        // СТАТИЧЕСКИЕ.
        // .valueOf() - преобразование различных типов данных в спринг.
        int a = 100;
        System.out.println(String.valueOf(a));

        // .format() - возвращает форматированную по заданному шаблону строку.
        String string = String.format("Привет, %s! Я знаю, что тебе %d лет...", "Владимир", 20);
        System.out.println(string);

        // .join() - соединяет последовательность строк. В начале указывается разделитель, между строками, в случае необходимости.
        String string1 = String.join("-", "2025", "12", "25");

        // .copyValueOf() - копирует символы из массива символов и склеивает их в строку.
        char[] chars = {'J', 'a', 'v', 'a'};
        String string2 = String.copyValueOf(chars);
        String string3 = String.copyValueOf(chars, 2, 2);
        System.out.println(string2 + "\n" + string3);

        // Методы объекта String:
        String text = "Hello Java";

        // .length() - получаем длинну строки.
        System.out.println(text.length());

        // .charAt(номер_индекса) - выводит символ в указанной позиции в строке.
        System.out.println(text.charAt(2));

        // .inexOf(элемент) - находит первое вхождение элоемента.
        // .lastIndexOf(элемент) - находит последнее вхождение элемента.
        int first = text.indexOf('l');
        int second = text.lastIndexOf('l');
        System.out.println(first + " " + second);

        boolean empty = "".isEmpty(); // проверка на пустоту.
        boolean blank = "     \t\n".isBlank(); // в этом методе пробелы тоже считаются пустотой.
        System.out.println(empty + " " + blank);

        String name = "Java";
        
    }
}
