        public InputStream stream(Void value) {

  @BenchmarkMode(Mode.SampleTime)
public class MethodDescriptorBenchmark {
import org.openjdk.jmh.annotations.Benchmark;
 */
 * you may not use this file except in compliance with the License.
        @Override
    if ((path = (AsciiString) imd.geRawMethodName(method)) != null) {

  @BenchmarkMode(Mode.SampleTime)
      path = new AsciiString("/" + method.getFullMethodName());
  MethodDescriptor<Void, Void> method = MethodDescriptor.<Void, Void>newBuilder()
  }
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
import java.io.InputStream;
/*
}
  public AsciiString direct() {
        @Override
import org.openjdk.jmh.annotations.State;
 * You may obtain a copy of the License at
/**
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
import org.openjdk.jmh.annotations.BenchmarkMode;
  public AsciiString transportSpecific() {
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
  @Benchmark
      .setType(MethodDescriptor.MethodType.UNARY)
 * Copyright 2016 The gRPC Authors
    return path;
package io.grpc.netty;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        public Void parse(InputStream stream) {
          return null;
 * limitations under the License.
import java.io.ByteArrayInputStream;
  /** Foo bar. */
  @BenchmarkMode(Mode.SampleTime)
 *
    }
import org.openjdk.jmh.annotations.OutputTimeUnit;
          return new ByteArrayInputStream(new byte[]{});
  InternalMethodDescriptor imd = new InternalMethodDescriptor(InternalKnownTransport.NETTY);
      .setFullMethodName("Service/Method")
      };
    AsciiString path;
  @OutputTimeUnit(TimeUnit.NANOSECONDS)

      .setRequestMarshaller(marshaller)
  byte[] directBytes = new AsciiString("/" + method.getFullMethodName()).toByteArray();

  public AsciiString old() {


 * Licensed under the Apache License, Version 2.0 (the "License");


import io.grpc.InternalMethodDescriptor;

 * distributed under the License is distributed on an "AS IS" BASIS,
 * Benchmark for Method Descriptors.
import org.openjdk.jmh.annotations.Mode;
@State(Scope.Benchmark)
  @Benchmark
import io.grpc.MethodDescriptor;
  }
    return new AsciiString(directBytes, false);
  /** Foo bar. */
      .build();
 *

  private static final MethodDescriptor.Marshaller<Void> marshaller =
import java.util.concurrent.TimeUnit;
      .setResponseMarshaller(marshaller)
    return new AsciiString("/" + method.getFullMethodName());
 */
import io.netty.util.AsciiString;
 * See the License for the specific language governing permissions and
  }
  @Benchmark
import io.grpc.InternalKnownTransport;
 * Unless required by applicable law or agreed to in writing, software
      imd.setRawMethodName(method, path);
        }
        }
import org.openjdk.jmh.annotations.Scope;
  /** Foo bar. */
      new MethodDescriptor.Marshaller<Void>() {


