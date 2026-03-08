  @OutputTimeUnit(TimeUnit.NANOSECONDS)
    }
  public CallOptions withOptionDuplicates() {
 * limitations under the License.
    shuffledCustomOptions = new ArrayList<>(customOptions);
   * Adding custom call options, overwritting existing keys.
import java.util.List;
   */
 */

 * See the License for the specific language governing permissions and
import org.openjdk.jmh.annotations.Param;
  @Setup
/*
 * Copyright 2016 The gRPC Authors
    for (int i = 0; i < customOptionsCount; i++) {
  }
   */

 * Unless required by applicable law or agreed to in writing, software
  }
    CallOptions opts = CallOptions.DEFAULT;
  private List<CallOptions.Key<String>> customOptions;
    customOptions = new ArrayList<>(customOptionsCount);
  @Benchmark
 *
    return opts;

import org.openjdk.jmh.annotations.Mode;
  /**
    }
 * Call options benchmark.
 */
  @BenchmarkMode(Mode.SampleTime)
    CallOptions opts = allOpts;
 *
  /**
import java.util.concurrent.TimeUnit;
      customOptions.add(CallOptions.Key.createWithDefault("name " + i, "defaultvalue"));

  }
    allOpts = CallOptions.DEFAULT;
  public void setUp() throws Exception {
import java.util.ArrayList;
import java.util.Random;
    return opts;
  @Benchmark
@State(Scope.Benchmark)

  private List<CallOptions.Key<String>> shuffledCustomOptions;
    }
    for (int i = 1; i < shuffledCustomOptions.size(); i++) {
  public int customOptionsCount;

 *     http://www.apache.org/licenses/LICENSE-2.0

import org.openjdk.jmh.annotations.OutputTimeUnit;

  private CallOptions allOpts;
    }
package io.grpc;
      allOpts = allOpts.withOption(customOptions.get(i), "value");
  @BenchmarkMode(Mode.SampleTime)
import java.util.Collections;
import org.openjdk.jmh.annotations.BenchmarkMode;
    // Make the shuffling deterministic
 * You may obtain a copy of the License at
   */
    Collections.shuffle(shuffledCustomOptions, new Random(1));
      opts = opts.withOption(customOptions.get(i), "value");
public class CallOptionsBenchmark {
}
  @Param({"1", "2", "4", "8"})

   * Setup.
 * Licensed under the Apache License, Version 2.0 (the "License");

  public CallOptions withOption() {
import org.openjdk.jmh.annotations.State;
    for (int i = 0; i < customOptionsCount; i++) {
import org.openjdk.jmh.annotations.Scope;
   * Adding custom call options without duplicate keys.
import org.openjdk.jmh.annotations.Setup;

  /**
    for (int i = 0; i < customOptions.size(); i++) {
import org.openjdk.jmh.annotations.Benchmark;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      opts = opts.withOption(shuffledCustomOptions.get(i), "value2");
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
 * you may not use this file except in compliance with the License.
 *
/**
