 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0


  @OutputTimeUnit(TimeUnit.NANOSECONDS)
 * Benchmark for {@link StatsTraceContext}.
import io.grpc.MethodDescriptor;
 * distributed under the License is distributed on an "AS IS" BASIS,
        new ClientStreamTracer[] { new ClientStreamTracer() {} }, Attributes.EMPTY, emptyMetadata);
  @BenchmarkMode(Mode.SampleTime)
      Collections.emptyList();
  }
  private final Metadata emptyMetadata = new Metadata();
}

   */
@State(Scope.Benchmark)
import io.grpc.ServerStreamTracer;
        serverStreamTracerFactories, methodName, emptyMetadata);
   * Javadoc comment.
/**
import java.util.concurrent.TimeUnit;
  private final String methodName = MethodDescriptor.generateFullMethodName("service", "method");
 * See the License for the specific language governing permissions and
import java.util.List;
 *
  public StatsTraceContext newServerContext_empty() {
 * limitations under the License.
    return StatsTraceContext.newServerContext(
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
import java.util.Collections;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.OutputTimeUnit;

  @BenchmarkMode(Mode.SampleTime)
  /**
package io.grpc.internal;
  public StatsTraceContext newClientContext() {
import org.openjdk.jmh.annotations.State;
import io.grpc.Attributes;
/*
 */
   * Javadoc comment.
   */
import io.grpc.Metadata;
import org.openjdk.jmh.annotations.Benchmark;

 *
  }
  @Benchmark
  @Benchmark
 * You may obtain a copy of the License at
 * Copyright 2017 The gRPC Authors
public class StatsTraceContextBenchmark {
    return StatsTraceContext.newClientContext(
 */
import org.openjdk.jmh.annotations.Mode;
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.ClientStreamTracer;

 *
import org.openjdk.jmh.annotations.BenchmarkMode;
  /**
  private final List<ServerStreamTracer.Factory> serverStreamTracerFactories =

