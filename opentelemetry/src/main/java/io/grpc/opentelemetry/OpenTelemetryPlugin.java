 * You may obtain a copy of the License at


import io.grpc.Metadata;

import io.opentelemetry.api.common.AttributesBuilder;
    return true;
   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * conditionally delegating to it. But this is needed by CSM until ChannelBuilders have a
    default void inboundTrailers(Metadata trailers) {}
}
  interface ClientStreamPlugin {
  default boolean enablePluginForChannel(String target) {
 */


   * per-call metrics.
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
    ClientStreamPlugin newClientStreamPlugin();
 *
 * limitations under the License.
package io.grpc.opentelemetry;
      return options;
  interface ClientCallPlugin {
  /**

 *
   * Limited ability to disable the plugin based on the target. This only has an effect for
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.CallOptions;
    default void inboundHeaders(Metadata headers) {}

  }
interface OpenTelemetryPlugin {
/**
  ClientCallPlugin newClientCallPlugin();
    default void addMetadata(Metadata toMetadata) {}

 * Copyright 2024 The gRPC Authors
    default CallOptions filterCallOptions(CallOptions options) {
  }
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0

    default void addLabels(AttributesBuilder to) {}
  ServerStreamPlugin newServerStreamPlugin(Metadata inboundMetadata);
 * you may not use this file except in compliance with the License.
 * Injects behavior into {@link GrpcOpenTelemetry}.
   * consistent target over their life; currently specifying nameResolverFactory can change the
 *

/*
  interface ServerStreamPlugin {

    default void addLabels(AttributesBuilder to) {}
 * Unless required by applicable law or agreed to in writing, software
   * <p>Ideally this method wouldn't exist and it'd be handled by wrapping GrpcOpenTelemetry and
   *
 */
   * target's scheme.
  }
    }

