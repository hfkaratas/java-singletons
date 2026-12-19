package com.fkaratas.singletons.impl;

import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import org.junit.jupiter.api.Test;

import com.fkaratas.singletons.impl.fixes.ClassicSingletonReflectionFix;

class ReflectionAttacksTest {

	@Test
	void testEagerSingleton() throws Exception {
		Constructor<A_EagerSingleton> constructor = getAccessibleConstructor(A_EagerSingleton.class);
		A_EagerSingleton newInstance = constructor.newInstance();
		assertNotSame(newInstance, A_EagerSingleton.INSTANCE);
	}

	@Test
	void testClassicSingleton() throws Exception {
		Constructor<B_ClassicSingleton> constructor = getAccessibleConstructor(B_ClassicSingleton.class);
		B_ClassicSingleton newInstance = constructor.newInstance();
		assertNotSame(newInstance, B_ClassicSingleton.getInstance());
	}

	@Test
	void testThreadSafeSingleton() throws Exception {
		Constructor<C_ThreadSafeSingleton> constructor = getAccessibleConstructor(C_ThreadSafeSingleton.class);
		C_ThreadSafeSingleton newInstance = constructor.newInstance();
		assertNotSame(newInstance, C_ThreadSafeSingleton.getInstance());
	}

	@Test
	void testDoubleCheckSingleton() throws Exception {
		Constructor<D_DoubleCheckSingleton> constructor = getAccessibleConstructor(D_DoubleCheckSingleton.class);
		D_DoubleCheckSingleton newInstance = constructor.newInstance();
		assertNotSame(newInstance, D_DoubleCheckSingleton.getInstance());
	}

	@Test
	void testImplicitlySynchronizedSingleton() throws Exception {
		Constructor<E_ImplicitlySynchronizedSingleton> constructor = getAccessibleConstructor(
				E_ImplicitlySynchronizedSingleton.class);
		E_ImplicitlySynchronizedSingleton newInstance = constructor.newInstance();
		assertNotSame(newInstance, E_ImplicitlySynchronizedSingleton.getInstance());
	}

	@Test
	void testEnumSingleton() throws Exception {
		Constructor<F_EnumSingleton> constructor = getAccessibleConstructor(F_EnumSingleton.class);
		assertThrows(IllegalArgumentException.class, //
				() -> constructor.newInstance());
	}

	@Test
	void testClassicSingletonReflectionFix() throws Exception {
		ClassicSingletonReflectionFix.getInstance();

		Constructor<ClassicSingletonReflectionFix> constructor = getAccessibleConstructor(
				ClassicSingletonReflectionFix.class);
		assertThrows(InvocationTargetException.class, //
				() -> constructor.newInstance());
	}

	private static <T> Constructor<T> getAccessibleConstructor(Class<T> clazz) {
		Constructor<T> constructor = (Constructor<T>) clazz.getDeclaredConstructors()[0];
		constructor.setAccessible(true);
		return constructor;
	}

}
