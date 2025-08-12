package com.arya;

public class Mythread extends Thread{
	
	public void run() {
		for (int i=1; i<=5;i++) {
			System.out.println(":thread running"+i);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			}
	}
	public static void main(String[] args) {
		Mythread m = new Mythread();
		m.start();
	}
	
		
	}

	

