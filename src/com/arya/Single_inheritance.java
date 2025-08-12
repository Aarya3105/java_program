package com.arya;

class Father {
	public void property() {
		System.out.println("3 BHK");

	}
}

class Child extends Father {

}

public class Single_inheritance {
	public static void main(String[] args) {
		Child obj = new Child();
		obj.property();
	}

}
