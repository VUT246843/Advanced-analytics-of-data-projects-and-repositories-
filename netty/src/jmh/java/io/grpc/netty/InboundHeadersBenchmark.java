  @BenchmarkMode(Mode.AverageTime)
  /**
  //  Http2Headers grpcRequestHeaders = new GrpcHttp2RequestHeaders(4);
  //  long grpcResponseHeadersBytes = GraphLayout.parseInstance(grpcResponseHeaders).totalSize();
    setupRequestHeaders();
    bh.consume(headers.method());
    bh.consume(headers.get(CONTENT_TYPE_HEADER));
  //  long defaultResponseHeadersBytes =
 * See the License for the specific language governing permissions and
  // */
  //  Http2Headers defaultResponseHeaders = new DefaultHttp2Headers(true, 9);
  }
    requestHeaders[i++] = AsciiString.of("/google.pubsub.v2.PublisherService/CreateTopic");
    bh.consume(headers.add(responseHeaders[2], responseHeaders[3]));
  /**
import io.netty.handler.codec.http2.DefaultHttp2Headers;

  /**
    requestHeaders[i++] = AsciiString.of("1S");
  @CompilerControl(CompilerControl.Mode.INLINE)

  }

    requestHeaders[i++] = AsciiString.of("trailers");

    requestHeaders[i++] = AsciiString.of("pubsub.googleapis.com");

  @OutputTimeUnit(TimeUnit.NANOSECONDS)
 * Unless required by applicable law or agreed to in writing, software

 *
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
  //      grpcRequestHeadersBytes, defaultRequestHeadersBytes);
  @BenchmarkMode(Mode.AverageTime)
  }
   * Checkstyle.

    bh.consume(headers.add(responseHeaders[0], responseHeaders[1]));
    requestHeaders[i++] = AsciiString.of("gzip");
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
import org.openjdk.jmh.annotations.Benchmark;
  //public static void main(String... args) {
  private static void setupRequestHeaders() {
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2ResponseHeaders;
}
  //    grpcRequestHeaders.add(requestHeaders[i], requestHeaders[i + 1]);
@State(Scope.Thread)
 * Copyright 2016 The gRPC Authors
  //  System.out.printf("gRPC Request Headers: %d bytes%nNetty Request Headers: %d bytes%n",
    requestHeaders = new AsciiString[18];

import java.util.concurrent.TimeUnit;
  @Benchmark
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.openjdk.jmh.infra.Blackhole;
  }
    bh.consume(Utils.convertHeaders(headers));
   */

    requestHeaders[i++] = AsciiString.of("grpc-encoding");
    requestHeaders[i++] = AsciiString.of("content-type");

    requestHeaders[i] = AsciiString.of("Bearer y235.wef315yfh138vh31hv93hv8h3v");
import io.netty.handler.codec.http2.Http2Headers;
  //    grpcResponseHeaders.add(responseHeaders[i], responseHeaders[i + 1]);
    requestHeaders[i++] = AsciiString.of(":method");

 * distributed under the License is distributed on an "AS IS" BASIS,
import static io.grpc.netty.Utils.CONTENT_TYPE_HEADER;
  //  }
  @Benchmark

import org.openjdk.jmh.annotations.Scope;
import io.netty.util.AsciiString;
  //  }
 * Benchmarks for {@link GrpcHttp2RequestHeaders} and {@link GrpcHttp2ResponseHeaders}.
  //}
 * limitations under the License.

   * Checkstyle.
/*
    requestHeaders[i++] = AsciiString.of("authorization");
  @Benchmark

    bh.consume(Utils.convertHeaders(headers));
      bh.consume(headers.add(requestHeaders[i], requestHeaders[i + 1]));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
  /**

  // Headers taken from the gRPC spec.
    requestHeaders[i++] = AsciiString.of("grpc-timeout");

  //  Http2Headers defaultRequestHeaders = new DefaultHttp2Headers(true, 9);
 */
  //  long c = 10L;

  //    defaultRequestHeaders.add(requestHeaders[i], requestHeaders[i + 1]);
package io.grpc.netty;
  @CompilerControl(CompilerControl.Mode.INLINE)
   */
 * You may obtain a copy of the License at
    }
  }
  private static void clientHandler(Blackhole bh, Http2Headers headers) {
  // * Prints the size of the header objects in bytes. Needs JOL (Java Object Layout) as a
import org.openjdk.jmh.annotations.CompilerControl;
    requestHeaders[i++] = AsciiString.of("POST");
  private static void serverHandler(Blackhole bh, Http2Headers headers) {

    responseHeaders = new AsciiString[4];
    requestHeaders[i++] = AsciiString.of(":scheme");

    // NettyClientHandler does not directly access headers, but convert to Metadata immediately.
    int i = 0;
    responseHeaders[i++] = AsciiString.of("200");
    for (int i = 0; i < requestHeaders.length; i += 2) {
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2RequestHeaders;

  public void defaultHeaders_clientHandler(Blackhole bh) {
  //  long grpcRequestHeadersBytes = GraphLayout.parseInstance(grpcRequestHeaders).totalSize();
public class InboundHeadersBenchmark {
  public void defaultHeaders_serverHandler(Blackhole bh) {
  @BenchmarkMode(Mode.AverageTime)
   * Checkstyle.
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
  ///**
/**
    responseHeaders[i++] = AsciiString.of(":status");
  //  System.out.printf("gRPC Response Headers: %d bytes%nNetty Response Headers: %d bytes%n",
import org.openjdk.jmh.annotations.State;
    clientHandler(bh, new GrpcHttp2ResponseHeaders(2));
import org.openjdk.jmh.annotations.Mode;
  static {

  @OutputTimeUnit(TimeUnit.NANOSECONDS)
import static io.grpc.netty.Utils.TE_TRAILERS;
  //  Http2Headers grpcResponseHeaders = new GrpcHttp2RequestHeaders(4);
  //      GraphLayout.parseInstance(defaultResponseHeaders).totalSize();
  }
  }
  public void grpcHeaders_clientHandler(Blackhole bh) {
  @BenchmarkMode(Mode.AverageTime)
    requestHeaders[i++] = AsciiString.of("te");
    requestHeaders[i++] = AsciiString.of("http");
    // Sequence of headers accessed in NettyServerHandler
  //  for (int i = 0; i < requestHeaders.length; i += 2) {
  //    defaultResponseHeaders.add(responseHeaders[i], responseHeaders[i + 1]);
   */
 *
  //  for (int i = 0; i < responseHeaders.length; i += 2) {
  }

   */
    bh.consume(headers.path());
  private static void setupResponseHeaders() {
    setupResponseHeaders();
  private static AsciiString[] requestHeaders;
    clientHandler(bh, new DefaultHttp2Headers(true, 2));
    requestHeaders[i++] = AsciiString.of("application/grpc+proto");
  public void grpcHeaders_serverHandler(Blackhole bh) {
  private static AsciiString[] responseHeaders;
    requestHeaders[i++] = AsciiString.of(":path");
  //      grpcResponseHeadersBytes, defaultResponseHeadersBytes);
    bh.consume(headers.get(CONTENT_TYPE_HEADER));
    responseHeaders[i++] = AsciiString.of("grpc-encoding");
 *
  @Benchmark
  //  int m = ((int) c) / 20;
    responseHeaders[i] = AsciiString.of("gzip");

import org.openjdk.jmh.annotations.BenchmarkMode;
    requestHeaders[i++] = AsciiString.of(":authority");
import org.openjdk.jmh.annotations.OutputTimeUnit;

    bh.consume(headers.get(TE_TRAILERS));
  //      GraphLayout.parseInstance(defaultRequestHeaders).totalSize();
  }
   *  Checkstyle.
  //  long defaultRequestHeadersBytes =
    int i = 0;
    serverHandler(bh, new DefaultHttp2Headers(true, 9));
  // * dependency.
    serverHandler(bh, new GrpcHttp2RequestHeaders(4));
