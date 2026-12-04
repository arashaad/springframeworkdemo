package org.arashaad;

public class Alien {

    private int age;

    public Alien(){
        System.out.println("Object created..");
    }
    public void code(){
        System.out.println("Coding...");
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        System.out.println("setter called");
        this.age = age;
    }
}
