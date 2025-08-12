package com.arya;

class Animals {
	void eat() {
		System.out.println("Animal can eat");
	}
}



class Dog extends Animals {
	void meat() {
		System.out.println("can eat meat");
	}
}

class Puppy extends Dog {
	void meat() {
		System.out.println("drinks milk");
	}
}

public class Lab08 {
	public static void main(String[] args) {
		Puppy obj = new Puppy();
		obj.meat();

	}
}
