package com.designPatterns.creational;

enum CarType {
	TATA, HONDA, HYUNDAI
}

interface Car {
	public void drive();
}

class Tata implements Car {

	@Override
	public void drive() {
		System.out.println("Drive Tata car");
	}

}

class Honda implements Car {

	@Override
	public void drive() {
		System.out.println("Drive Honda car");
	}
}

class Hyundai implements Car {

	@Override
	public void drive() {
		System.out.println("Drive Hyundai car");
	}
}

class CarFactory {

	public static Car createCar(CarType type) throws Exception {
		switch (type) {
		case TATA:
			return new Tata();
		case HONDA:
			return new Honda();
		case HYUNDAI:
			return new Hyundai();
		default:
			throw new IllegalArgumentException("Illegal car Type");
		}
	}
}

public class FactoryDesign2 {

	public static void main(String[] args) {
		try {
			Car car = CarFactory.createCar(CarType.TATA);
			car.drive();
			Car car1 = CarFactory.createCar(CarType.HONDA);
			car1.drive();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
