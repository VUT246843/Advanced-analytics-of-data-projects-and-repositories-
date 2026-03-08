 * See the License for the specific language governing permissions and
    }
   * Javadoc comment.
  private final Context cu = Context.current().withValue(key, 8888);
  @GroupThreads(6)
 *
import org.openjdk.jmh.annotations.OutputTimeUnit;
 * You may obtain a copy of the License at
  public int attachDetach() {
import org.openjdk.jmh.annotations.State;
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
  }
    Context old = cu.attach();
  /**

}
import java.util.concurrent.TimeUnit;
 * limitations under the License.
import org.openjdk.jmh.annotations.GroupThreads;
      return key.get();
  @Benchmark
package io.grpc;
 * Licensed under the Apache License, Version 2.0 (the "License");
      Context.current().detach(old);
  @BenchmarkMode(Mode.SampleTime)

 * you may not use this file except in compliance with the License.
    try {
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
/*


 * distributed under the License is distributed on an "AS IS" BASIS,
public class AttachDetachBenchmark {
 *
/** StatusBenchmark. */
import org.openjdk.jmh.annotations.Mode;

    } finally {
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
 * Copyright 2016 The gRPC Authors
import org.openjdk.jmh.annotations.Scope;
  private final Context.Key<Integer> key = Context.keyWithDefault("key", 9999);
import org.openjdk.jmh.annotations.BenchmarkMode;
@State(Scope.Benchmark)
import org.openjdk.jmh.annotations.Benchmark;
   */
