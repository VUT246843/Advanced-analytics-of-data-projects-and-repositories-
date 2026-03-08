  }
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.opentelemetry;

 * You may obtain a copy of the License at

 *
 *
public interface InternalOpenTelemetryPlugin extends OpenTelemetryPlugin {
  ClientCallPlugin newClientCallPlugin();
 */
 * limitations under the License.
/*
}

@Internal
    ClientStreamPlugin newClientStreamPlugin();
 * Unless required by applicable law or agreed to in writing, software
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 * Accessors for making plugins.
 * you may not use this file except in compliance with the License.
/**
    @Override
 * Copyright 2024 The gRPC Authors
import io.grpc.Internal;

 * See the License for the specific language governing permissions and
 */
  interface ClientCallPlugin extends OpenTelemetryPlugin.ClientCallPlugin {
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,

  interface ClientStreamPlugin extends OpenTelemetryPlugin.ClientStreamPlugin {
  }
