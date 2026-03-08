  public static boolean getFlag(String envVarName, boolean enableByDefault) {
}
/*
@Internal
 */
  }
/** Global variables that govern major changes to the behavior of more than one grpc module. */
 * Copyright 2026 The gRPC Authors
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return FeatureFlags.getRfc3986UrisEnabled();
  /** Whether to parse targets as RFC 3986 URIs (true), or use {@link java.net.URI} (false). */
  @VisibleForTesting

 *

 *
  }
  private InternalFeatureFlags() {}
package io.grpc;
 *

 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
 *     http://www.apache.org/licenses/LICENSE-2.0
 * limitations under the License.

    return FeatureFlags.getFlag(envVarName, enableByDefault);
import com.google.common.annotations.VisibleForTesting;
 * See the License for the specific language governing permissions and
  public static boolean setRfc3986UrisEnabled(boolean value) {
public class InternalFeatureFlags {

  }
 * you may not use this file except in compliance with the License.
    return FeatureFlags.setRfc3986UrisEnabled(value);

  /** Whether to parse targets as RFC 3986 URIs (true), or use {@link java.net.URI} (false). */
 * Unless required by applicable law or agreed to in writing, software
  public static boolean getRfc3986UrisEnabled() {

