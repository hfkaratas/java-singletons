package com.fkaratas.singletons.impl.fixes;

import java.io.Serializable;

public class ClassicSingletonSerializationFix implements Serializable {
	private static final long serialVersionUID = 1L;
	private static ClassicSingletonSerializationFix instance;

	private ClassicSingletonSerializationFix() {
	}

	public static ClassicSingletonSerializationFix getInstance() {
		if (instance == null) {
			instance = new ClassicSingletonSerializationFix();
		}
		return instance;
	}

	public void doSomething() {
		// ...
	}

	private Object readResolve() {
		return instance;
	}
}
