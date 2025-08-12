package com.arya;

public class SimpleArrays {

	public static void main(String[] args) {
		int[] number = { 10, 20, 30, 40, 50 };
		String[] names = { "grace", "alice", "rachel", };
		System.out.println(number[2]);
		System.out.println(names[1]);
		for (int i = 0; i <= number.length; ++i) {
			System.out.println(number[i]);
		}
	}

}
