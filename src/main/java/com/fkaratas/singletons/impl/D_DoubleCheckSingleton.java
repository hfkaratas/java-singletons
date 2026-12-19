package com.fkaratas.singletons.impl;

public class D_DoubleCheckSingleton {
	private static volatile D_DoubleCheckSingleton instance;

	private D_DoubleCheckSingleton() {
	}

	public static D_DoubleCheckSingleton getInstance() {
		if (instance == null) {
			synchronized (D_DoubleCheckSingleton.class) {
				if (instance == null) {
					instance = new D_DoubleCheckSingleton();
				}
			}
		}
		return instance;
	}

	public void doSomething() {
		// ...
	}
}
