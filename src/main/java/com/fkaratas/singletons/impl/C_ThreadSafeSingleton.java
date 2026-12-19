package com.fkaratas.singletons.impl;

public class C_ThreadSafeSingleton {
	private static volatile C_ThreadSafeSingleton instance;

	private C_ThreadSafeSingleton() {
	}

	public static synchronized C_ThreadSafeSingleton getInstance() {
		if (instance == null) {
			instance = new C_ThreadSafeSingleton();
		}
		return instance;
	}

	public void doSomething() {
		// ...
	}
}
