}
   * Note that this limit is clamped between 1 entry and 8,388,608 entries, and new
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */
 * See the License for the specific language governing permissions and
package io.grpc.xds;

import io.grpc.ExperimentalApi;
 * distributed under the License is distributed on an "AS IS" BASIS,

  // Same as RingHashLoadBalancerProvider.DEFAULT_MAX_RING_SIZE

  private static volatile long ringSizeCap = DEFAULT_RING_SIZE_CAP;
 * You may obtain a copy of the License at
    ringSizeCap = Math.min(MAX_RING_SIZE_CAP, ringSizeCap);
   */
  /**

  @VisibleForTesting
  private RingHashOptions() {} // Prevent instantiation
  static final long MAX_RING_SIZE_CAP = 8 * 1024 * 1024L;
 *     http://www.apache.org/licenses/LICENSE-2.0
import com.google.common.annotations.VisibleForTesting;
    return RingHashOptions.ringSizeCap;
    RingHashOptions.ringSizeCap = ringSizeCap;
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/9718")

 *

 * you may not use this file except in compliance with the License.
 * Utility class that provides a way to configure ring hash size limits. This is applicable
 * Licensed under the Apache License, Version 2.0 (the "License");
 * a tradeoff between client memory consumption and accuracy of load balancing weight
 */
   * Set the global limit for the min and max number of ring hash entries per ring.
  }
 *
 * for clients that use the ring hash load balancing policy. Note that size limits involve
 *
/**
  public static long getRingSizeCap() {
public final class RingHashOptions {
  // Limits ring hash sizes to restrict client memory usage.
  static final long DEFAULT_RING_SIZE_CAP = 4 * 1024L;
   * that range. Defaults initially to 4096 entries.
  @VisibleForTesting
 * Unless required by applicable law or agreed to in writing, software
 */

  /**
/*
   * limits lying outside that range will be silently moved to the nearest number within
 * limitations under the License.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/9718")
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/9718")
  public static void setRingSizeCap(long ringSizeCap) {
  }
   * Get the global limit for min and max ring hash sizes.
    ringSizeCap = Math.max(1, ringSizeCap);
 * Copyright 2021 The gRPC Authors
  // Same as ClientXdsClient.DEFAULT_RING_HASH_LB_POLICY_MAX_RING_SIZE
 * representations. Also see https://github.com/grpc/proposal/pull/338.
