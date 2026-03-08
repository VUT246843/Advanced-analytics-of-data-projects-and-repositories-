 *     http://www.apache.org/licenses/LICENSE-2.0
    return builder.buildTransportServers(streamTracerFactories);

}
 * distributed under the License is distributed on an "AS IS" BASIS,
/**
    builder.setTransportTracerFactory(transportTracerFactory);

  }
import io.grpc.internal.TransportTracer;
  }
import java.util.List;
 * Unless required by applicable law or agreed to in writing, software
      TransportTracer.Factory transportTracerFactory) {
  }
 * You may obtain a copy of the License at
  public static void setStatsEnabled(OkHttpServerBuilder builder, boolean value) {
 *
 * Copyright 2022 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
/*
@Internal
      List<? extends ServerStreamTracer.Factory> streamTracerFactories) {
  public static void setTransportTracerFactory(OkHttpServerBuilder builder,

 * See the License for the specific language governing permissions and
import io.grpc.Internal;
 */

  public static InternalServer buildTransportServers(OkHttpServerBuilder builder,

 *
 *
  private InternalOkHttpServerBuilder() {}

 * Internal {@link OkHttpServerBuilder} accessor.  This is intended for usage internal to
package io.grpc.okhttp;
import io.grpc.ServerStreamTracer;
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
 * the gRPC team.  If you *really* think you need to use this, contact the gRPC team first.
 * limitations under the License.
    builder.setStatsEnabled(value);
public final class InternalOkHttpServerBuilder {
import io.grpc.internal.InternalServer;
