 * Copyright 2026 The gRPC Authors

/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * See the License for the specific language governing permissions and
public final class InternalEquivalentAddressGroup {
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
  /**
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
}
  public static final Attributes.Key<Long> ATTR_WEIGHT = EquivalentAddressGroup.ATTR_WEIGHT;
@Internal
package io.grpc;
   * Must not be zero. The weight is proportional to the other endpoints; if an endpoint's weight is
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
  private InternalEquivalentAddressGroup() {}
   */
   * twice that of another endpoint, it is intended to receive twice the load.
   * Endpoint weight for load balancing purposes. While the type is Long, it must be a valid uint32.
 * You may obtain a copy of the License at

 * you may not use this file except in compliance with the License.

