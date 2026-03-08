
              new Object(),
      }
    List<Context.Key<Object>> keys = new ArrayList<>();
          Context.ROOT.withValues(
                  new Object(),
      contexts.add(Context.ROOT.withValue(keys.get(0), new Object()));
              keys.get(0),
    }
import org.openjdk.jmh.annotations.BenchmarkMode;
 */
              .withValues(

  public void testContextLookup(ContextState state, Blackhole bh) {
 * See the License for the specific language governing permissions and
                  keys.get(3), new Object(), keys.get(4), new Object(), keys.get(5), new Object()));
  @BenchmarkMode(Mode.SampleTime)
              .get(2)

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    List<Context> contexts = new ArrayList<>();
 * Licensed under the Apache License, Version 2.0 (the "License");
              new Object(),
import org.openjdk.jmh.annotations.Setup;
 * limitations under the License.
          contexts
      contexts.add(
public class ReadBenchmark {
                  new Object()));
import org.openjdk.jmh.annotations.OutputTimeUnit;
  @State(Scope.Benchmark)
      contexts.add(
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
                  keys.get(4),
        keys.add(Context.key("Key" + i));
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
import java.util.concurrent.TimeUnit;
import java.util.List;
package io.grpc;
              new Object(),
 *

import org.openjdk.jmh.infra.Blackhole;
 *
      contexts.add(Context.ROOT.withValues(keys.get(0), new Object(), keys.get(1), new Object()));
    public void setup() {
  }
 * Copyright 2017 The gRPC Authors
/*
 * distributed under the License is distributed on an "AS IS" BASIS,
              keys.get(1),
              new Object()));

                  new Object(),
    }
 * You may obtain a copy of the License at
              .withValues(
  }
import org.openjdk.jmh.annotations.Mode;

      contexts.add(
              keys.get(2),
          contexts
import java.util.ArrayList;
              .get(3)
                  keys.get(7),
 * you may not use this file except in compliance with the License.
 * Unless required by applicable law or agreed to in writing, software
      contexts.add(contexts.get(0).withValue(keys.get(1), new Object()));
      contexts.add(
}
import org.openjdk.jmh.annotations.Benchmark;
              keys.get(0), new Object(), keys.get(1), new Object(), keys.get(2), new Object()));
      contexts.add(
          Context.ROOT.withValues(
              keys.get(3),
  @Benchmark
      }
import org.openjdk.jmh.annotations.Scope;
    @Setup
          contexts.get(1).withValues(keys.get(2), new Object(), keys.get(3), new Object()));
                  keys.get(6),
      for (int i = 0; i < 8; i++) {
        bh.consume(key.get(ctx));
    for (Context.Key<?> key : state.keys) {
import org.openjdk.jmh.annotations.State;
      for (Context ctx : state.contexts) {
  public static class ContextState {
  /** Perform the read operation. */
                  new Object(),
/** Read benchmark. */
                  keys.get(5),
