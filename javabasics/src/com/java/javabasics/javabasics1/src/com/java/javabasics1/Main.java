package com.java.javabasics1;


public class Main {

    public static void main(String[] args) {
        
        Dog dog = new Dog();   // Dog is a class and dog is an object of the Dog class.
        Cat cat = new Cat();   // Cat is a class and cat is an object of the Cat class.

        dog.name = "tommy";    // variable assignment
        dog.age = 3;

        dog.bark();            // method call
        dog.sleep();           // method call

        cat.name = "joolie";   // variable assignment
        cat.meow();            // method call
    }
}

