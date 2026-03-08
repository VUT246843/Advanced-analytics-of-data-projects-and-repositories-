  }
 * default Census tracing implementation.
    return censusTracing.getClientInterceptor();
  /**
    CensusTracingModule censusTracing =
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.census;
  /**
 *
   */

 * See the License for the specific language governing permissions and
public final class InternalCensusTracingAccessor {
 * You may obtain a copy of the License at
import io.grpc.Internal;
  // Prevent instantiation.
    return censusTracing.getServerTracerFactory();
import io.grpc.ServerStreamTracer;

   */
  }
import io.grpc.ClientInterceptor;
 * limitations under the License.


    CensusTracingModule censusTracing =
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
  public static ServerStreamTracer.Factory getServerStreamTracerFactory() {
 */
/**
            Tracing.getPropagationComponent().getBinaryFormat());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
            Tracing.getTracer(),
 */
        new CensusTracingModule(
   * Returns a {@link ServerStreamTracer.Factory} with default tracing implementation.
        new CensusTracingModule(
  public static ClientInterceptor getClientInterceptor() {
 *
  }
            Tracing.getPropagationComponent().getBinaryFormat());
 * Copyright 2019 The gRPC Authors
import io.opencensus.trace.Tracing;
 * Unless required by applicable law or agreed to in writing, software
@Internal
  private InternalCensusTracingAccessor() {

   * Returns a {@link ClientInterceptor} with default tracing implementation.
}
 * Accessor for getting {@link ClientInterceptor} or {@link ServerStreamTracer.Factory} with
/*
            Tracing.getTracer(),

 * Licensed under the Apache License, Version 2.0 (the "License");
