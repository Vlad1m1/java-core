package javacore.base.class_and_objects;

public class Main {
    public static void main(String[] args) {
        // А это экземпляр класса (его единица) - объект.
        Employee employee1 = new Employee("Владимир", 21);
        System.out.println(employee1.toString());
    }
}
