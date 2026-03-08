 *
@Internal
 *
   * @param xdsServer Target URI of the xDS server with which the XdsClient is communicating.
 * See the License for the specific language governing permissions and
  default void reportServerFailure(long serverFailure, String xdsServer) {
 * limitations under the License.
 * Copyright 2024 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Reports number of valid and invalid resources.
import io.grpc.Internal;
 *
}
   *
  default void reportResourceUpdates(long validResourceCount, long invalidResourceCount,
  }

   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */
public interface XdsClientMetricReporter {

 * Interface for reporting metrics from the xDS client.
   * @param validResourceCount Number of resources that were valid.
 * distributed under the License is distributed on an "AS IS" BASIS,
      String xdsServer, String resourceType) {
   * Reports number of xDS servers going from healthy to unhealthy.
  }
   *
 * Unless required by applicable law or agreed to in writing, software
/*
 */


 * you may not use this file except in compliance with the License.

/**
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
  /**
package io.grpc.xds.client;
 */
   * @param serverFailure Number of xDS server failures.
   * @param invalidResourceCount Number of resources that were invalid.
   * @param resourceType Type of XDS resource (e.g., "envoy.config.listener.v3.Listener").
   * @param xdsServer Target URI of the xDS server with which the XdsClient is communicating.

 * You may obtain a copy of the License at
