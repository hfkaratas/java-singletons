package com.fkaratas.singletons.impl.variants;

import java.io.Serializable;

public class ClassicSingletonSerialization implements Serializable {
	private static final long serialVersionUID = 1L;
	private static ClassicSingletonSerialization instance;

	private ClassicSingletonSerialization() {
	}

	public static ClassicSingletonSerialization getInstance() {
		if (instance == null) {
			instance = new ClassicSingletonSerialization();
		}
		return instance;
	}

	public void doSomething() {
		// ...
	}
}
