package com.fkaratas.singletons.benchmark;

import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

public class BenchmarkRunner {

    public static void main(String[] args) throws Exception {
    	Options options = new OptionsBuilder() //
    			.include(".*" + SingletonBenchmark.class.getSimpleName() + ".*") //
    			.build();
    	new Runner(options).run();
    }
    
}
