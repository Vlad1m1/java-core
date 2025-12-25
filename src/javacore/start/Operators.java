package javacore.start;

public class Operators {
    public static void main(String[] args) {
        /*
        Ещё больший прикол - это операторы. Их очень много. :)
         */

        /*
        Начнём с базы - +,-,*,/
        % - получаем остаток от деления.
         */

        int a = 10;
        int b = 3;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a / b);
        System.out.println(a % b);
        System.out.println(a * b);

        /*
        Теперь перейдём к инкрементам и декрементам.
        Разберём сначала инкремент.
         */

        System.out.println(a++); // постфиксный - сначала используем/выводим старое значение, потом прибавляю 1
        System.out.println(++a); // префиксный - сначала меняю значение на единичку, потом использую/вывожу

        // А теперь декремент
        System.out.println(a--); // постфиксный - сначала вывожу/использую старое значение, потом убавляю на единичку
        System.out.println(--a); // префиксный - сначала убавляю на единицу, потом вывожу

        // есть ещё и вот такие приколы: +=, -=, /=, %=, *= - сокращённые операторы, когда мы выполняем действия.
        // по отношению к одной и той же переменой.
        // А, да, чуть не забыл = - оператор присваивания. :)
        a *= 3; // a = a * 3;
        System.out.println(a + "\n");
        a += 3; // a = a + 3;
        System.out.println(a + "\n");
        a -= 3; // a = a - 3;
        System.out.println(a + "\n");
        a %= 3; // a = a % 3;
        System.out.println(a + "\n");
        a = 30;
        System.out.println(a + "\n");
        a /= 3; // a = a / 3;
        System.out.println(a + "\n");

        /*
        Операторы сравнения, возвращают true или false - булевый тип
         */
        System.out.println("Вспомним занчение a: " + a);
        System.out.println("Вспомним занчение b: " + b);
        boolean bool = a == b; // равно
        System.out.println(bool + "\n");
        bool = a != b; // не равно
        System.out.println(bool + "\n");
        bool = a > b; // больше
        System.out.println(bool + "\n");
        bool = a < b; // меньше
        System.out.println(bool + "\n");
        bool = a >= b; // больше или равно
        System.out.println(bool + "\n");
        bool = a <= b; // Меньше или равно
        System.out.println(bool + "\n");

        /*
        Приколы не закончились. Операторы для работы с булом в студию:
        && - И, || ИЛИ, ! - НЕ, ^ - ИСКЛЮЧАЮЩЕЕ ИЛИ (XOR)
         */
        boolean bool1 = true;
        boolean bool2 = false;
        System.out.println("bool1: " + bool1);
        System.out.println("bool2: " + bool2);
        System.out.println(bool1 && bool2);
        System.out.println(bool1 || bool2);
        System.out.println(!bool2);
        System.out.println(bool1 ^ bool2);

        // Оператор побитового отрицания (и такой есть, да) ~
        // Как работает - было 7, стало -7 - 1 = -8 (так со всеми числами, приписываем спереди минус и убавляем на один)
        System.out.println(~7);

        /*
        Тернарный оператор
        (выражение, которое даёт true или false) ? что будем делать, если true : что будем делать, если false.
        Пример:
        (если так и не понял, дождись if/else.
         */
        System.out.println(a < b ? "a больше b" : "a меньше b");

        /*
        Побитовые операторы: &, |, ^, ~ (да, она сюда входит), >> (сдвиг по битам вправо), << (сдвиг по битам влево).
         */
        int num1 = 15;
        int num2 = 3;
        int rezult = num1 & num2;
        System.out.println(rezult + "\n");

        rezult = num1 | num2;
        System.out.println(rezult + "\n");

        rezult = num1 ^ num2;
        System.out.println(rezult + "\n");

        /*
        Немного отдельно про операторы сдвига бита.
        По факту, можно сказать, что сколько раз мы сдвигаем бит, столько раз мы делим (если сдвиг влево) или умножаем (если сдвиг вправо) число на 2.
         */

        num1 >>= 1;
        System.out.println(num1);

        num1 <<= 1;
        System.out.println(num1);

        // Есть ещё беззнаковые сдвиги вправо.
        int c = -8;
        int d = c >>> 4;
        System.out.println(d);

        /*
        Также есть их сокращения, в случае, если делаем действия с одной и той же переменной, их я выполнять не буду
        &=
        |=
        ^=
        >>=
        <<=
        >>>=
         */

        // Остальные операторы рассмотрим позже.
    }
}
