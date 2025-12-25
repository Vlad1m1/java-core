package javacore.base.class_and_objects;

// Так называемый класс - чертёж нашего объекта, или инструкция для будущей бизнес-логики чего-либо.
public class Employee {
    private String name;
    private int age;
    private int socialInsuranceNumber;
    private int taxNumber;

    public Employee(String name, int age, int socialInsuranceNumber, int taxNumber) {
        this.name = name;
        this.age = age;
        this.socialInsuranceNumber = socialInsuranceNumber;
        this.taxNumber = taxNumber;
    }

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(int socialInsuranceNumber) {
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    public int getTaxNumber() {
        return taxNumber;
    }

    public void setTaxNumber(int taxNumber) {
        this.taxNumber = taxNumber;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", socialInsuranceNumber=" + socialInsuranceNumber +
                ", taxNumber=" + taxNumber +
                '}';
    }
}
