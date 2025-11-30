package com.designPatterns.creational;

class SingleObject {
	private static SingleObject instance;

	private SingleObject() {
	}

	public static SingleObject getInstance() {
		if (instance == null) {
			instance = new SingleObject();
		}
		return instance;
	}
}

public class SingletonDesign {

	public static void main(String[] args) {
		SingleObject instance = SingleObject.getInstance();
		System.out.println(instance);
		SingleObject instance1 = SingleObject.getInstance();
		System.out.println(instance1);

	}
}
