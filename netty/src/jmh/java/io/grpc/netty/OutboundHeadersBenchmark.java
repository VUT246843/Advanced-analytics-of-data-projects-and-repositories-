    return Utils.convertClientHeaders(metadata, scheme, defaultPath, authority, Utils.HTTP_METHOD,
  public void setUp() throws Exception {

  public Http2Headers convertClientHeaders() {
import org.openjdk.jmh.annotations.Benchmark;
    headersEncoder.encodeHeaders(1, headers, scratchBuffer);
        userAgent);
import io.grpc.Metadata.AsciiMarshaller;
import java.util.concurrent.TimeUnit;
  /**
import org.openjdk.jmh.annotations.State;
      metadata.put(Metadata.Key.of("key-" + i, keyMarshaller), UUID.randomUUID().toString());
public class OutboundHeadersBenchmark {
import io.netty.handler.codec.http2.Http2Headers;
 * Copyright 2016 The gRPC Authors
  @BenchmarkMode(Mode.SampleTime)
package io.grpc.netty;
/**
 */
 *
  @BenchmarkMode(Mode.SampleTime)
    for (int i = 0; i < headerCount; i++) {
  @Param({"1", "5", "10", "20"})
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.Metadata;
import io.netty.buffer.UnpooledByteBufAllocator;
  }
import io.netty.buffer.ByteBuf;
        Utils.convertClientHeaders(metadata, scheme, defaultPath, authority, Utils.HTTP_METHOD,
  };
  @Benchmark
   */
  private final ByteBuf scratchBuffer = UnpooledByteBufAllocator.DEFAULT.buffer(4096);
  @Benchmark
 * Header encoding benchmark.
@State(Scope.Benchmark)
      return value;
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * you may not use this file except in compliance with the License.
  public ByteBuf encodeClientHeaders() throws Exception {
 * Unless required by applicable law or agreed to in writing, software
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
  @BenchmarkMode(Mode.SampleTime)
    public String toAsciiString(String value) {
import java.util.UUID;
  public int headerCount;
  private final Http2HeadersEncoder headersEncoder = new DefaultHttp2HeadersEncoder();
 *
    return scratchBuffer;

import org.openjdk.jmh.annotations.Setup;


 * Licensed under the Apache License, Version 2.0 (the "License");
    scratchBuffer.clear();
import org.openjdk.jmh.annotations.OutputTimeUnit;
    @Override
  @Setup
    return Utils.convertServerHeaders(metadata);
   * This will encode the random metadata fields, and repeatedly lookup the default other headers.
import org.openjdk.jmh.annotations.Param;

  private final AsciiString scheme = new AsciiString("https");
 */
 * limitations under the License.
import io.netty.handler.codec.http2.Http2HeadersEncoder;
import io.netty.util.AsciiString;
import org.openjdk.jmh.annotations.BenchmarkMode;

  private final AsciiString defaultPath = new AsciiString("/Service.MethodMethodMethod");

  private final AsciiString userAgent = new AsciiString("grpc-java-netty");
  @Benchmark

  }
  private final Metadata metadata = new Metadata();
      return serialized;
  private final AsciiString authority = new AsciiString("authority.googleapis.bogus");
  }
    public String parseAsciiString(String serialized) {
    Http2Headers headers =
 * You may obtain a copy of the License at

            userAgent);
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Mode;
  public Http2Headers convertServerHeaders() {
    }
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
    @Override
  @OutputTimeUnit(TimeUnit.NANOSECONDS)

 * See the License for the specific language governing permissions and
/*
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
import io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder;
  private final AsciiMarshaller<String> keyMarshaller = new AsciiMarshaller<String>() {
  }
    }
}
