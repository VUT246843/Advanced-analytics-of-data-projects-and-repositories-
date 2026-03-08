      boolean recordStartedRpcs,
    return censusStats.getServerTracerFactory();

      boolean recordFinishedRpcs,
    return censusStats.getClientInterceptor();
 */
  }
   */
            propagateTags, recordStartedRpcs, recordFinishedRpcs, recordRealTimeMetrics, false);
  private static final Supplier<Stopwatch> STOPWATCH_SUPPLIER = new Supplier<Stopwatch>() {
  public static ServerStreamTracer.Factory getServerStreamTracerFactory(
 *
 *
import io.grpc.ClientInterceptor;
            recordFinishedRpcs,
        new CensusStatsModule(
    CensusStatsModule censusStats =
      Tagger tagger,
 * limitations under the License.
      boolean recordRealTimeMetrics,
@Internal
      boolean recordRealTimeMetrics) {
        new CensusStatsModule(
  }
      TagContextBinarySerializer tagCtxSerializer,
 */
      Tagger tagger,
import com.google.common.base.Stopwatch;
 * Copyright 2019 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
            recordRetryMetrics);
 *
import com.google.common.base.Supplier;
      boolean recordStartedRpcs,
 * You may obtain a copy of the License at
      boolean propagateTags,
/**
 * default Census stats implementation.
  }
      boolean recordStartedRpcs,
            propagateTags, recordStartedRpcs, recordFinishedRpcs, recordRealTimeMetrics,
    public Stopwatch get() {
      StatsRecorder statsRecorder,
      TagContextBinarySerializer tagCtxSerializer,


    CensusStatsModule censusStats =
    CensusStatsModule censusStats =
    return censusStats.getServerTracerFactory();
   */
import io.opencensus.tags.Tagger;
import io.opencensus.tags.propagation.TagContextBinarySerializer;
  }
        new CensusStatsModule(
 * Licensed under the Apache License, Version 2.0 (the "License");
            true, /* propagateTags */

            recordRealTimeMetrics,
  public static ClientInterceptor getClientInterceptor(
}

      Supplier<Stopwatch> stopwatchSupplier,

      boolean recordFinishedRpcs,
  /**
            false);
      StatsRecorder statsRecorder,

  // Prevent instantiation.
      boolean recordFinishedRpcs,
public final class InternalCensusStatsAccessor {
   * Returns a {@link ServerStreamTracer.Factory} with default stats implementation.
  public static ClientInterceptor getClientInterceptor(
            recordRealTimeMetrics,
        new CensusStatsModule(
   * Returns a {@link ServerStreamTracer.Factory} with custom stats implementation.
      boolean recordRealTimeMetrics) {
  private InternalCensusStatsAccessor() {
            tagger, tagCtxSerializer, statsRecorder, stopwatchSupplier,
            recordRetryMetrics);
      boolean recordRetryMetrics) {

 * Accessor for getting {@link ClientInterceptor} or {@link ServerStreamTracer.Factory} with
  /**
    }
  };
  public static ServerStreamTracer.Factory getServerStreamTracerFactory(
            tagger, tagCtxSerializer, statsRecorder, stopwatchSupplier,
 * See the License for the specific language governing permissions and

            true, /* propagateTags */
      boolean propagateTags,
      boolean recordRealTimeMetrics,
      boolean recordFinishedRpcs,
      Supplier<Stopwatch> stopwatchSupplier,
            recordStartedRpcs,
 * Unless required by applicable law or agreed to in writing, software
            recordStartedRpcs,
  /**
            recordFinishedRpcs,
 * you may not use this file except in compliance with the License.
    @Override
   * Returns a {@link ClientInterceptor} with custom stats implementation.
   * Returns a {@link ClientInterceptor} with default stats implementation.
import io.grpc.ServerStreamTracer;
            STOPWATCH_SUPPLIER,
   */
    CensusStatsModule censusStats =
    return censusStats.getClientInterceptor();
/*
      return Stopwatch.createUnstarted();
package io.grpc.census;
   */
            STOPWATCH_SUPPLIER,
 * distributed under the License is distributed on an "AS IS" BASIS,
      boolean recordRetryMetrics) {
import io.grpc.Internal;
  /**
      boolean recordStartedRpcs,
import io.opencensus.stats.StatsRecorder;
 *     http://www.apache.org/licenses/LICENSE-2.0
