package com.fkaratas.singletons.impl;

public class B_ClassicSingleton {
	private static B_ClassicSingleton instance;

	private B_ClassicSingleton() {
	}

	public static B_ClassicSingleton getInstance() {
		if (instance == null) {
			instance = new B_ClassicSingleton();
		}
		return instance;
	}

	public void doSomething() {
		// ...
	}
}
