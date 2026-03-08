      attr = attr.toBuilder().set(keys[i], new Object()).build();
import java.util.concurrent.TimeUnit;
 *     http://www.apache.org/licenses/LICENSE-2.0
    for (int i = 0; i < iterations; i++) {
import org.openjdk.jmh.annotations.State;
   * Javadoc.
  /**
import org.openjdk.jmh.annotations.Param;
  }
  /**

}
    }
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
  public int iterations;

   */
  @BenchmarkMode(Mode.SampleTime)
  @Benchmark
 *

import org.openjdk.jmh.annotations.Benchmark;
  @Benchmark
  @Param({"1", "2", "10"})
    keys = new Attributes.Key[iterations];
  @BenchmarkMode(Mode.SampleTime)
import org.openjdk.jmh.annotations.Setup;
 *
    Attributes attr = base;
 *
/*
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
  @SuppressWarnings({"unchecked", "rawtypes"})
 * Unless required by applicable law or agreed to in writing, software
      withValue = withValue.toBuilder().set(keys[i], "yes").build();
 * Copyright 2017 The gRPC Authors
package io.grpc;
 * You may obtain a copy of the License at
  public Object lookup() {
 */
  public Attributes.Key<Object>[] keys;

    return withValue.get(keys[0]);
   */
import org.openjdk.jmh.annotations.OutputTimeUnit;

      keys[i] = Attributes.Key.create("any");

  public Attributes base = Attributes.EMPTY;
 * Javadoc.
 * See the License for the specific language governing permissions and
   */
import org.openjdk.jmh.annotations.BenchmarkMode;
  public Attributes chain() {
  }
 * distributed under the License is distributed on an "AS IS" BASIS,

    }
@State(Scope.Benchmark)
 */
  public Attributes withValue = base;
 * limitations under the License.
import org.openjdk.jmh.annotations.Mode;

import org.openjdk.jmh.annotations.Scope;
  /**
  public void setUp() {
  @Setup
public class AttributesBenchmark {
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.

   * Javadoc.
    return attr;
    for (int i = 0; i < iterations; i++) {
/**

   * Javadoc.
