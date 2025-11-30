package com.designPatterns.creational;

enum SingletonEnumSafe {
	Instance;

	public void getStatus() {
		System.out.println("status is running from singleton enum");
	}
}

public class SingletonEnum {

	public static void main(String[] args) {
		SingletonEnumSafe enum1 = SingletonEnumSafe.Instance;
		enum1.getStatus();
		SingletonEnumSafe enum2 = SingletonEnumSafe.Instance;
		System.out.println(enum1==enum2);
	}
}
