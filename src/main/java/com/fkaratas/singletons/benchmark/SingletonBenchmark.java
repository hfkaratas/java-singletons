package com.fkaratas.singletons.benchmark;

import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Threads;
import org.openjdk.jmh.annotations.Warmup;

import com.fkaratas.singletons.impl.A_EagerSingleton;
import com.fkaratas.singletons.impl.B_ClassicSingleton;
import com.fkaratas.singletons.impl.C_ThreadSafeSingleton;
import com.fkaratas.singletons.impl.D_DoubleCheckSingleton;
import com.fkaratas.singletons.impl.E_ImplicitlySynchronizedSingleton;
import com.fkaratas.singletons.impl.F_EnumSingleton;
import com.fkaratas.singletons.impl.variants.ClassicSingletonSerialization;
import com.fkaratas.singletons.impl.variants.DoubleCheckSingletonAtomicReference;

@Fork(value = 1, warmups = 1)
@Threads(10)
@Warmup(iterations = 5, batchSize = 1)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@BenchmarkMode({ Mode.AverageTime, Mode.Throughput })
@Measurement(iterations = 5)
@State(Scope.Benchmark)
public class SingletonBenchmark {

	@Benchmark
	public void a_eagerSingleton() {
		A_EagerSingleton.INSTANCE.doSomething();
	}

	@Benchmark
	public void b_classicSingleton() {
		B_ClassicSingleton.getInstance().doSomething();
	}

	@Benchmark
	public void c_threadSafeSingleton() {
		C_ThreadSafeSingleton.getInstance().doSomething();
	}

	@Benchmark
	public void d_doubleCheckSingleton() {
		D_DoubleCheckSingleton.getInstance().doSomething();
	}

	@Benchmark
	public void e_implicitlySynchronizedSingleton() {
		E_ImplicitlySynchronizedSingleton.getInstance().doSomething();
	}

	@Benchmark
	public void f_enumSingleton() {
		F_EnumSingleton.INSTANCE.doSomething();
	}

	@Benchmark
	public void g_classicSingletonSerialization() {
		ClassicSingletonSerialization.getInstance().doSomething();
	}

	@Benchmark
	public void h_doubleCheckSingletonAtomicReference() {
		DoubleCheckSingletonAtomicReference.getInstance().doSomething();
	}

}
