import io.opencensus.trace.SpanContext;
          View.Name.create("grpc.io/client/sent_compressed_message_bytes_per_rpc"),
import com.google.common.annotations.VisibleForTesting;


          "Compressed message bytes received per client RPC attempt",
          "Compressed message bytes sent per client RPC attempt",
      View.create(
          Arrays.asList(GRPC_CLIENT_METHOD, GRPC_CLIENT_STATUS));
 * See the License for the specific language governing permissions and
 *

}
          Arrays.asList(GRPC_SERVER_METHOD, GRPC_SERVER_STATUS));

// OpenCensus library.
@VisibleForTesting
 *

import io.opencensus.stats.Measure.MeasureDouble;
  public static final View GRPC_CLIENT_API_LATENCY_VIEW =
 * distributed under the License is distributed on an "AS IS" BASIS,

      RpcViewConstants.GRPC_CLIENT_SENT_BYTES_PER_RPC_VIEW.getAggregation();
          GRPC_CLIENT_RECEIVED_BYTES_PER_RPC,
  static final Aggregation AGGREGATION_WITH_BYTES_HISTOGRAM =
import static io.opencensus.contrib.grpc.metrics.RpcMeasureConstants.GRPC_SERVER_RECEIVED_BYTES_PER_RPC;

/**
          View.Name.create("grpc.io/client/api_latency"),
          View.Name.create("grpc.io/server/received_compressed_message_bytes_per_rpc"),
          View.Name.create("grpc.io/server/sent_compressed_message_bytes_per_rpc"),
import static io.opencensus.contrib.grpc.metrics.RpcMeasureConstants.GRPC_CLIENT_RECEIVED_BYTES_PER_RPC;
 */
      View.create(
 * removed once the new views are added in OpenCensus library.
 * Licensed under the Apache License, Version 2.0 (the "License");
  public static CallOptions.Key<SpanContext> CLIENT_TRACE_SPAN_CONTEXT_KEY
import io.grpc.CallOptions;
          Arrays.asList(GRPC_SERVER_METHOD, GRPC_SERVER_STATUS));
 * Unless required by applicable law or agreed to in writing, software

 *
import java.util.Arrays;
import static io.opencensus.contrib.grpc.metrics.RpcMeasureConstants.GRPC_CLIENT_STATUS;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          "Compressed message bytes sent per server RPC",
import io.opencensus.stats.View;
          "ms");
import io.opencensus.contrib.grpc.metrics.RpcViewConstants;
          "Compressed message bytes received per server RPC",
          Arrays.asList(GRPC_CLIENT_METHOD, GRPC_CLIENT_STATUS));
      = CallOptions.Key.createWithDefault("Client span context for tracing", SpanContext.INVALID);
import io.opencensus.stats.Measure;
 * you may not use this file except in compliance with the License.
          Arrays.asList(GRPC_CLIENT_METHOD, GRPC_CLIENT_STATUS));
      View.create(
import static io.opencensus.contrib.grpc.metrics.RpcMeasureConstants.GRPC_SERVER_METHOD;
package io.grpc.census.internal;

 * limitations under the License.
  static final Aggregation AGGREGATION_WITH_MILLIS_HISTOGRAM =
import static io.opencensus.contrib.grpc.metrics.RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_RPC;
  public static final MeasureDouble API_LATENCY_PER_CALL =
      View.create(

          GRPC_SERVER_RECEIVED_BYTES_PER_RPC,
  public static final View GRPC_CLIENT_SENT_COMPRESSED_MESSAGE_BYTES_PER_RPC_VIEW =
          GRPC_SERVER_SENT_BYTES_PER_RPC,
          API_LATENCY_PER_CALL,
          "grpc.io/client/api_latency",
  public static final View GRPC_SERVER_RECEIVED_COMPRESSED_MESSAGE_BYTES_PER_RPC_VIEW =
          AGGREGATION_WITH_BYTES_HISTOGRAM,

          "Time taken by gRPC to complete an RPC from application's perspective",
 * You may obtain a copy of the License at
/*
 * Temporary holder class for the observability specific OpenCensus constants. The class will be
 *     http://www.apache.org/licenses/LICENSE-2.0
          GRPC_CLIENT_SENT_BYTES_PER_RPC,
          "Time taken by gRPC to complete an RPC from application's perspective",
          AGGREGATION_WITH_BYTES_HISTOGRAM,
      View.create(
          AGGREGATION_WITH_BYTES_HISTOGRAM,
import static io.opencensus.contrib.grpc.metrics.RpcMeasureConstants.GRPC_CLIENT_METHOD;
  private ObservabilityCensusConstants() {}
 */
      RpcViewConstants.GRPC_CLIENT_ROUNDTRIP_LATENCY_VIEW.getAggregation();
          AGGREGATION_WITH_MILLIS_HISTOGRAM,

import io.opencensus.stats.Aggregation;
  public static final View GRPC_CLIENT_RECEIVED_COMPRESSED_MESSAGE_BYTES_PER_RPC_VIEW =
import static io.opencensus.contrib.grpc.metrics.RpcMeasureConstants.GRPC_SERVER_STATUS;
  public static final View GRPC_SERVER_SENT_COMPRESSED_MESSAGE_BYTES_PER_RPC_VIEW =

// TODO(dnvindhya): Remove metric and view definitions from this class once it is moved to
          AGGREGATION_WITH_BYTES_HISTOGRAM,
public final class ObservabilityCensusConstants {
          View.Name.create("grpc.io/client/received_compressed_message_bytes_per_rpc"),
import static io.opencensus.contrib.grpc.metrics.RpcMeasureConstants.GRPC_SERVER_SENT_BYTES_PER_RPC;

      Measure.MeasureDouble.create(
 * Copyright 2023 The gRPC Authors
