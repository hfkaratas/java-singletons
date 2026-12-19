package com.fkaratas.singletons.impl.variants;

import java.util.concurrent.atomic.AtomicReference;

public class DoubleCheckSingletonAtomicReference {
	private static AtomicReference<DoubleCheckSingletonAtomicReference> instance;

	private DoubleCheckSingletonAtomicReference() {
	}

	public static DoubleCheckSingletonAtomicReference getInstance() {
		if (instance == null) {
			synchronized (DoubleCheckSingletonAtomicReference.class) {
				if (instance == null) {
					instance = new AtomicReference<>(new DoubleCheckSingletonAtomicReference());
				}
			}
		}
		return instance.get();
	}

	public void doSomething() {
		// ...
	}
}
