package com.fkaratas.singletons.impl;

public class E_ImplicitlySynchronizedSingleton {
	private static final class SingletonHolder {
		static final E_ImplicitlySynchronizedSingleton INSTANCE = new E_ImplicitlySynchronizedSingleton();
	}

	private E_ImplicitlySynchronizedSingleton() {}

	public static E_ImplicitlySynchronizedSingleton getInstance() {
		return SingletonHolder.INSTANCE;
	}
	
	public void doSomething() {
		// ...
	}
}
