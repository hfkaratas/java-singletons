package com.fkaratas.singletons.impl;

import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import org.junit.jupiter.api.Test;

import com.fkaratas.singletons.impl.fixes.ClassicSingletonSerializationFix;
import com.fkaratas.singletons.impl.variants.ClassicSingletonSerialization;

class SerializationAttacksTest {

	@Test
	void testClassicSingletonSerialization() {
		ClassicSingletonSerialization clone = genericClone(ClassicSingletonSerialization.getInstance());
		assertNotSame(clone, ClassicSingletonSerialization.getInstance());
	}

	@Test
	void testEnumSingleton() {
		F_EnumSingleton clone = genericClone(F_EnumSingleton.INSTANCE);
		assertSame(clone, F_EnumSingleton.INSTANCE);
	}

	@Test
	void testClassicSingletonSerializationFix() {
		ClassicSingletonSerializationFix clone = genericClone(ClassicSingletonSerializationFix.getInstance());
		assertSame(clone, ClassicSingletonSerializationFix.getInstance());
	}

	private static <T> T genericClone(T object) {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try (ObjectOutputStream oos = new ObjectOutputStream(baos)) {
			oos.writeObject(object);
		} catch (IOException e1) {
			e1.printStackTrace();
		}

		ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
		try (ObjectInputStream ois = new ObjectInputStream(bais)) {
			return (T) ois.readObject();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
