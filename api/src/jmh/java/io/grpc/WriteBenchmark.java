import org.openjdk.jmh.annotations.State;

 * Licensed under the Apache License, Version 2.0 (the "License");
import org.openjdk.jmh.annotations.BenchmarkMode;
        context = context.withValue(Context.key("preexisting_key" + i), val);
  @BenchmarkMode(Mode.SampleTime)
 *
    Object val = new Object();
        state.key2, state.val,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.OutputTimeUnit;
  public Context doWrite(ContextState state, Blackhole bh) {
    Context.Key<Object> key3 = Context.key("key3");
 *     http://www.apache.org/licenses/LICENSE-2.0
  /** Perform the write operation. */
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
      }
    public void setup() {
 * you may not use this file except in compliance with the License.
    public int preexistingKeys;

import org.openjdk.jmh.annotations.Benchmark;
  @Benchmark
    @Param({"0", "10", "25", "100"})
  }
import java.util.concurrent.TimeUnit;
 */
/*
      for (int i = 0; i < preexistingKeys; i++) {
 * You may obtain a copy of the License at
        state.key1, state.val,
  public static class ContextState {
import org.openjdk.jmh.annotations.Mode;
 *
    Context context;
        state.key4, state.val);
  @State(Scope.Thread)
    Context.Key<Object> key1 = Context.key("key1");
 * limitations under the License.
    }
import org.openjdk.jmh.annotations.Scope;

    Context.Key<Object> key4 = Context.key("key4");
    Context.Key<Object> key2 = Context.key("key2");
        state.key3, state.val,

 * Copyright 2017 The gRPC Authors
  }
    return state.context.withValues(
package io.grpc;
      context = Context.ROOT;
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Unless required by applicable law or agreed to in writing, software
/** Write benchmark. */
public class WriteBenchmark {
 * See the License for the specific language governing permissions and
}


import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.infra.Blackhole;
    @Setup
