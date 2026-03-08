
 *     http://www.apache.org/licenses/LICENSE-2.0
        @Override
  @Benchmark
import org.openjdk.jmh.annotations.OutputTimeUnit;
 * Copyright 2016 The gRPC Authors
package io.grpc;
import io.grpc.internal.GrpcUtil;
        public InputStream decompress(InputStream is) throws IOException {
 * Decomressor Registry encoding benchmark.
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
        GrpcUtil.MESSAGE_ACCEPT_ENCODING_KEY,
import java.util.UUID;
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
        InternalDecompressorRegistry.getRawAdvertisedMessageEncodings(reg));
 * Licensed under the Apache License, Version 2.0 (the "License");
        }
        }
      reg = reg.with(new Decompressor() {


  @BenchmarkMode(Mode.SampleTime)
      }, true);
  @Param({"0", "1", "2"})
import java.io.InputStream;
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
import org.openjdk.jmh.annotations.Benchmark;
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
        @Override

        public String getMessageEncoding() {
  /**
  public int extraEncodings;
    }
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
   * Javadoc comment.
import org.openjdk.jmh.annotations.BenchmarkMode;
  }

  @Setup
    m.put(
/**

 *
import io.grpc.internal.TransportFrameUtil;
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.openjdk.jmh.annotations.Mode;
    for (int i = 0; i < extraEncodings; i++) {


 *
}
    Metadata m = new Metadata();
 */
 */
@State(Scope.Benchmark)
public class DecompressorRegistryBenchmark {
/*
import org.openjdk.jmh.annotations.Setup;

    reg = DecompressorRegistry.getDefaultInstance();
    return TransportFrameUtil.toHttp2Headers(m);
  }

          return UUID.randomUUID().toString();
  public void setUp() throws Exception {
import org.openjdk.jmh.annotations.Param;
import java.util.concurrent.TimeUnit;
   */

  private DecompressorRegistry reg = DecompressorRegistry.getDefaultInstance();
  public byte[][] marshalOld() {
import java.io.IOException;
          return null;

