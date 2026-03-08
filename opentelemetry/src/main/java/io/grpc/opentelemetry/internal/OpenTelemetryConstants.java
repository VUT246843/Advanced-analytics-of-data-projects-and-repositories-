 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public static final List<Long> TRANSPARENT_RETRY_BUCKETS =
          0L, 1024L, 2048L, 4096L, 16384L, 65536L, 262144L, 1048576L, 4194304L, 16777216L,
 * See the License for the specific language governing permissions and

      AttributeKey.stringKey("grpc.disconnect_error");

 * distributed under the License is distributed on an "AS IS" BASIS,
          67108864L, 268435456L, 1073741824L, 4294967296L);
 *
  public static final AttributeKey<String> DISCONNECT_ERROR_KEY =

      AttributeKey.stringKey("grpc.lb.locality");
      ImmutableList.of(1L, 2L, 3L, 4L, 5L, 10L);
public final class OpenTelemetryConstants {

import java.util.List;

  public static final List<Double> LATENCY_BUCKETS =
  public static final AttributeKey<String> METHOD_KEY = AttributeKey.stringKey("grpc.method");
      io.grpc.Context.key("opentelemetry-baggage-key");

 * Licensed under the Apache License, Version 2.0 (the "License");
 * You may obtain a copy of the License at
 * limitations under the License.
  public static final io.grpc.Context.Key<Baggage> BAGGAGE_KEY =
  public static final AttributeKey<String> LOCALITY_KEY =
  public static final AttributeKey<String> BACKEND_SERVICE_KEY =
import io.opentelemetry.api.baggage.Baggage;
  @VisibleForTesting
 */

      ImmutableList.of(


      ImmutableList.of(

          0.025d, 0.03d,    0.04d,    0.05d,   0.065d,  0.08d,   0.1d,    0.13d,  0.16d,
  public static final String INSTRUMENTATION_SCOPE = "grpc-java";


          0.003d, 0.004d,   0.005d,   0.006d,  0.008d,  0.01d,   0.013d,  0.016d, 0.02d,
 * Unless required by applicable law or agreed to in writing, software
          0.2d,   0.25d,    0.3d,     0.4d,    0.5d,    0.65d,   0.8d,    1d,     2d,
 * Copyright 2023 The gRPC Authors

  public static final List<Long> RETRY_BUCKETS = ImmutableList.of(1L, 2L, 3L, 4L, 5L);
  public static final AttributeKey<String> TARGET_KEY = AttributeKey.stringKey("grpc.target");
  private OpenTelemetryConstants() {
import com.google.common.collect.ImmutableList;
 *
package io.grpc.opentelemetry.internal;
 *

}
      AttributeKey.stringKey("grpc.lb.backend_service");

import io.opentelemetry.api.common.AttributeKey;
      AttributeKey.stringKey("grpc.security_level");
  public static final AttributeKey<String> SECURITY_LEVEL_KEY =
  public static final List<Long> HEDGE_BUCKETS = ImmutableList.of(1L, 2L, 3L, 4L, 5L);
  public static final List<Long> SIZE_BUCKETS =
  public static final AttributeKey<String> STATUS_KEY = AttributeKey.stringKey("grpc.status");

/*
 *     http://www.apache.org/licenses/LICENSE-2.0
import com.google.common.annotations.VisibleForTesting;
  }


          0d,     0.00001d, 0.00005d, 0.0001d, 0.0003d, 0.0006d, 0.0008d, 0.001d, 0.002d,
          5d,     10d,      20d,      50d,     100d);
