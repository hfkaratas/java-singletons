package com.fkaratas.singletons.impl.fixes;

public class ClassicSingletonReflectionFix {
	private static ClassicSingletonReflectionFix instance;

	private ClassicSingletonReflectionFix() {
		if (instance != null) {
			throw new IllegalStateException("There can be only one!");
		}
	}

	public static ClassicSingletonReflectionFix getInstance() {
		if (instance == null) {
			instance = new ClassicSingletonReflectionFix();
		}
		return instance;
	}

	public void doSomething() {
		// ...
	}
}
