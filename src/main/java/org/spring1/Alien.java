package org.spring1;

public class Alien {

    private int age;
    private int salary;
    private Laptop lap;
    public Alien(){
        // Would Not print in case of the prototype scope if getBean(id) is not called
        System.out.println("Object Created ");
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Laptop getLap() {
        return lap;
    }

    public void setLap(Laptop lap) {
        this.lap = lap;
    }

    void code (){
        lap.Gen();
        System.out.println("Compiling...");
    }
}
