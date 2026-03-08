@VisibleForTesting
 * you may not use this file except in compliance with the License.
/** Holder class for the deprecated OpenCensus constants. */
 * Licensed under the Apache License, Version 2.0 (the "License");
      RpcMeasureConstants.RPC_SERVER_SERVER_ELAPSED_TIME;
      RpcMeasureConstants.RPC_CLIENT_UNCOMPRESSED_RESPONSE_BYTES;
  public static final MeasureLong RPC_CLIENT_FINISHED_COUNT =
 * You may obtain a copy of the License at
  public static final MeasureDouble RPC_SERVER_UNCOMPRESSED_RESPONSE_BYTES =
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      RpcMeasureConstants.RPC_CLIENT_FINISHED_COUNT;

 *
import io.opencensus.stats.Measure.MeasureDouble;
public final class DeprecatedCensusConstants {
 *
  public static final MeasureLong RPC_SERVER_ERROR_COUNT =

      RpcMeasureConstants.RPC_CLIENT_UNCOMPRESSED_REQUEST_BYTES;
  public static final MeasureLong RPC_SERVER_FINISHED_COUNT =
      RpcMeasureConstants.RPC_SERVER_FINISHED_COUNT;
 * limitations under the License.
  public static final MeasureDouble RPC_CLIENT_UNCOMPRESSED_REQUEST_BYTES =
import com.google.common.annotations.VisibleForTesting;
  private DeprecatedCensusConstants() {}

  public static final MeasureLong RPC_CLIENT_ERROR_COUNT =
 *     http://www.apache.org/licenses/LICENSE-2.0
      RpcMeasureConstants.RPC_SERVER_UNCOMPRESSED_RESPONSE_BYTES;
  public static final MeasureDouble RPC_CLIENT_UNCOMPRESSED_RESPONSE_BYTES =
import io.opencensus.contrib.grpc.metrics.RpcMeasureConstants;
  public static final MeasureDouble RPC_SERVER_UNCOMPRESSED_REQUEST_BYTES =
}
 * Unless required by applicable law or agreed to in writing, software
      RpcMeasureConstants.RPC_SERVER_ERROR_COUNT;
 * Copyright 2018 The gRPC Authors
 * See the License for the specific language governing permissions and
import io.opencensus.stats.Measure.MeasureLong;

 *
package io.grpc.census.internal;
/*
      RpcMeasureConstants.RPC_CLIENT_ERROR_COUNT;

      RpcMeasureConstants.RPC_SERVER_UNCOMPRESSED_REQUEST_BYTES;
 */
  public static final MeasureDouble RPC_SERVER_SERVER_ELAPSED_TIME =
@SuppressWarnings("deprecation")
