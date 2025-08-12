package com.arya;

class Animal {
    final String type = "Mammal";  
    final void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Cat extends Animal {
    String type = "Cat"; 
    void displayType() {
        System.out.println("Type in Cat class: " + type);
        System.out.println("Type in Animal class using super: " + super.type);
    }

    
}

public class Lab11 {
    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.displayType();
        cat.makeSound();
    }
}
