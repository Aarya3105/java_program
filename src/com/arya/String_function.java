package com.arya;

public class String_function {
	String name = "aarya";

	public void print() {
		System.out.println(name);
		System.out.println(name.concat(" " + "rahate"));
	}

	public static void main(String[] args) {
		String_function obj = new String_function();
		obj.print();
	}

}
