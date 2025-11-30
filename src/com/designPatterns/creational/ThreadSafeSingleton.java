package com.designPatterns.creational;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class SingleObjectTheadSafe {
	private static volatile SingleObjectTheadSafe instance;

	private SingleObjectTheadSafe() {}

	public static SingleObjectTheadSafe getInstance() {
		if (instance == null) {
			synchronized (SingleObjectTheadSafe.class) {
				if (instance == null)
					instance = new SingleObjectTheadSafe();
			}
		}
		return instance;
	}
}

public class ThreadSafeSingleton {
	public static void main(String[] args) {

//		Thread t = new Thread(() -> {
//			System.out.println(SingleObject.getInstance());
//		});
//		Thread t1 = new Thread(() -> {
//			System.out.println(SingleObject.getInstance());
//		});
//		t.start();
//		t1.start();

		ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(5);
		Runnable task = () -> {
			for (int i = 0; i < 10; i++) {
				System.out.println(SingleObjectTheadSafe.getInstance());
			}
		};
		newFixedThreadPool.execute(task);
		newFixedThreadPool.shutdown();
	}

}
