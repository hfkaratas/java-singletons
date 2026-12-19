package com.fkaratas.singletons.impl;

public class A_EagerSingleton {
	public static final A_EagerSingleton INSTANCE = new A_EagerSingleton();

	private A_EagerSingleton() {
	}

	public void doSomething() {
		// ...
	}
}
