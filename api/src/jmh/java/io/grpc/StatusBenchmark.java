   */
import org.openjdk.jmh.annotations.OutputTimeUnit;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
  /**
    return Status.CODE_KEY.parseBytes("15".getBytes(Charset.forName("US-ASCII")));

        "Unexpected RST in stream".getBytes(Charset.forName("US-ASCII")));
   * Javadoc comment.
import java.nio.charset.Charset;
package io.grpc;
  @BenchmarkMode(Mode.SampleTime)
 * Unless required by applicable law or agreed to in writing, software
 */
import org.openjdk.jmh.annotations.Scope;
 *
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
  @BenchmarkMode(Mode.SampleTime)
   */
    return Status.MESSAGE_KEY.toBytes("Some Error\nWasabi and Horseradish are the same");
  /**
  public String messageDecodeEscape() {
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Benchmark
  }
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
  }
  @Benchmark
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
   */
  @BenchmarkMode(Mode.SampleTime)

  public byte[] codeEncode() {
  @BenchmarkMode(Mode.SampleTime)
import org.openjdk.jmh.annotations.Benchmark;
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
  public Status codeDecode() {
import org.openjdk.jmh.annotations.BenchmarkMode;

    return Status.MESSAGE_KEY.toBytes("Unexpected RST in stream");
        "Some Error%10Wasabi and Horseradish are the same".getBytes(Charset.forName("US-ASCII")));
  /**
 * you may not use this file except in compliance with the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
}
    return Status.MESSAGE_KEY.parseBytes(

  @Benchmark
  @BenchmarkMode(Mode.SampleTime)
  }
import org.openjdk.jmh.annotations.Mode;
   * Javadoc comment.
  public String messageDecodePlain() {

  }
  public byte[] messageEncodePlain() {

  @OutputTimeUnit(TimeUnit.NANOSECONDS)
/*
public class StatusBenchmark {

    return Status.CODE_KEY.toBytes(Status.DATA_LOSS);
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
   */

  public byte[] messageEncodeEscape() {
  /**
   * Javadoc comment.
  @Benchmark

 *
  }
import java.util.concurrent.TimeUnit;
   * Javadoc comment.
   * Javadoc comment.
 * limitations under the License.
import org.openjdk.jmh.annotations.State;
  /**
/** StatusBenchmark. */
 *
  /**
  @BenchmarkMode(Mode.SampleTime)
  }
    return Status.MESSAGE_KEY.parseBytes(
   */

 * Copyright 2016 The gRPC Authors
   */
   * Javadoc comment.
  @Benchmark
  @Benchmark
