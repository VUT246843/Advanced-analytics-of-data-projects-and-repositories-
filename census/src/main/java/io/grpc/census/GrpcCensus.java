     */
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/12178")
  }
    CensusStatsModule censusStats =
  }
        new CensusStatsModule(
            Tracing.getPropagationComponent().getBinaryFormat());
    @Override
    }

    }
   * @param serverBuilder The server builder to configure.
  public <T extends ManagedChannelBuilder<T>> T configureChannelBuilder(T channelBuilder) {
import io.grpc.ServerBuilder;
}
 * Copyright 2025 The gRPC Authors
   *
   */
/**

    public GrpcCensus build() {
import io.grpc.ExperimentalApi;
  private static ClientInterceptor newClientStatsInterceptor() {
    return serverBuilder;
    }
  }
   */
   */
 * distributed under the License is distributed on an "AS IS" BASIS,
 *     http://www.apache.org/licenses/LICENSE-2.0
      channelBuilder.intercept(newClientStatsInterceptor());
     * Builds a new {@link GrpcCensus}.
            Tracing.getPropagationComponent().getBinaryFormat());
import io.opencensus.trace.Tracing;
    return censusTracing.getClientInterceptor();
    CensusTracingModule censusTracing =
   */
            false,
      this.statsEnabled = false;
      return this;
package io.grpc.census;
   * Builder for {@link GrpcCensus}.
  /**
  /**
    /**
public final class GrpcCensus {
            false,

  }

   */
   * Returns a {@link ClientInterceptor} with default tracing implementation.

import io.grpc.ManagedChannelBuilder;
 *




            STOPWATCH_SUPPLIER,
    this.tracingEnabled = builder.tracingEnabled;

   * Creates a new builder for {@link GrpcCensus}.
            true,
            true,
    CensusStatsModule censusStats =
 * you may not use this file except in compliance with the License.
    private boolean tracingEnabled = true;
        new CensusTracingModule(
  private static ServerStreamTracer.Factory newServerTracingStreamTracerFactory() {
   */
  }
import com.google.common.base.Stopwatch;
  }
   * Returns a {@link ServerStreamTracer.Factory} with default tracing implementation.
      serverBuilder.addStreamTracerFactory(newServerStatsStreamTracerFactory());
   *
      channelBuilder.intercept(newClientTracingInterceptor());
    return channelBuilder;
 *
            STOPWATCH_SUPPLIER,
import io.grpc.ServerStreamTracer;
 * limitations under the License.
    return censusStats.getClientInterceptor();
 *  The entrypoint for OpenCensus instrumentation functionality in gRPC.
    public Stopwatch get() {
 */
            true,
import io.grpc.ClientInterceptor;
    }
        new CensusTracingModule(
    return new Builder();

  /**
      return this;
 *
      return Stopwatch.createUnstarted();
   * @param channelBuilder The channel builder to configure.
    /**
   * @return The configured channel builder.
  /**
 *
   * Returns a {@link ServerStreamTracer.Factory} with default stats implementation.
 * You may obtain a copy of the License at
    CensusTracingModule censusTracing =

    }
  public static Builder newBuilder() {
    }

    return censusStats.getServerTracerFactory();
 *  <p>GrpcCensus uses {@link io.opencensus.api.OpenCensus} APIs for instrumentation.
  public <T extends ServerBuilder<T>> T configureServerBuilder(T serverBuilder) {
     * Disables stats collection.
import com.google.common.base.Supplier;
    if (tracingEnabled) {
    /**
    if (statsEnabled) {
            Tracing.getTracer(),
 * Unless required by applicable law or agreed to in writing, software
            true);
   * Configures a {@link ManagedChannelBuilder} to enable census stats and tracing.
    this.statsEnabled = builder.statsEnabled;
    return censusTracing.getServerTracerFactory();
    public Builder disableTracing() {
            true,
  }
    if (statsEnabled) {
      this.tracingEnabled = false;
    public Builder disableStats() {

      serverBuilder.addStreamTracerFactory(newServerTracingStreamTracerFactory());

 */
   */
  /**
  private final boolean statsEnabled;
  private final boolean tracingEnabled;
  /**
   * Returns a {@link ClientInterceptor} with default stats implementation.
  }
      return new GrpcCensus(this);
 * See the License for the specific language governing permissions and
        new CensusStatsModule(
  public static final class Builder {
  /**
  }
  };
     * Disables tracing.
    if (tracingEnabled) {

     */
   * Configures a {@link ServerBuilder} to enable census stats and tracing.

            true,
   * @return The configured server builder.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            Tracing.getTracer(),
   */
    }
            true,
    private Builder() {
  private GrpcCensus(Builder builder) {
  /**
  private static ServerStreamTracer.Factory newServerStatsStreamTracerFactory() {
    private boolean statsEnabled = true;
/*
     */

            true);
 * Licensed under the Apache License, Version 2.0 (the "License");
  private static final Supplier<Stopwatch> STOPWATCH_SUPPLIER = new Supplier<Stopwatch>() {
  private static ClientInterceptor newClientTracingInterceptor() {
    }
    }
 *
