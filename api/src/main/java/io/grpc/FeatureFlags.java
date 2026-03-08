  static boolean getFlag(String envVarName, boolean enableByDefault) {

  /** Whether to parse targets as RFC 3986 URIs (true), or use {@link java.net.URI} (false). */
    if (envVar != null) {
class FeatureFlags {

/*
    String envVar = System.getenv(envVarName);
  }

    if (enableByDefault) {
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * limitations under the License.
}
  }
      envVar = System.getProperty(envVarName);
 * Copyright 2026 The gRPC Authors
  /** Whether to parse targets as RFC 3986 URIs (true), or use {@link java.net.URI} (false). */

 * You may obtain a copy of the License at
    return enableRfc3986Uris;
import com.google.common.annotations.VisibleForTesting;
  private static boolean enableRfc3986Uris = getFlag("GRPC_ENABLE_RFC3986_URIS", false);
    enableRfc3986Uris = value;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    if (envVar == null) {
  static boolean setRfc3986UrisEnabled(boolean value) {
    } else {
    }
 *
 * Unless required by applicable law or agreed to in writing, software
      envVar = envVar.trim();

  static boolean getRfc3986UrisEnabled() {
  @VisibleForTesting
    }
      return Strings.isNullOrEmpty(envVar) || Boolean.parseBoolean(envVar);
  private FeatureFlags() {}
 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
      return !Strings.isNullOrEmpty(envVar) && Boolean.parseBoolean(envVar);

 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
    boolean prevValue = enableRfc3986Uris;

  }
 *
    return prevValue;
 */
import com.google.common.base.Strings;
package io.grpc;
