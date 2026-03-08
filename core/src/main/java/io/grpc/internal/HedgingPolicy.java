  HedgingPolicy(int maxAttempts, long hedgingDelayNanos, Set<Code> nonFatalStatusCodes) {
import java.util.Set;
  final long hedgingDelayNanos;
        .toString();
  @Override
  public boolean equals(Object other) {
      return true;
@Immutable
    return Objects.hashCode(maxAttempts, hedgingDelayNanos, nonFatalStatusCodes);
  @Override
        .add("nonFatalStatusCodes", nonFatalStatusCodes)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
final class HedgingPolicy {
    return MoreObjects.toStringHelper(this)
  }

package io.grpc.internal;
      return false;
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
import com.google.common.base.MoreObjects;
 * limitations under the License.
 *
  }
/**
   * logging warnings already, so we avoid repeating args check here.
  final int maxAttempts;
  public String toString() {

 * See the License for the specific language governing permissions and
        .add("maxAttempts", maxAttempts)
  }

    if (this == other) {
import io.grpc.Status.Code;
  public int hashCode() {
  @Override
    if (other == null || getClass() != other.getClass()) {
 * You may obtain a copy of the License at

/*
    this.hedgingDelayNanos = hedgingDelayNanos;
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
        && hedgingDelayNanos == that.hedgingDelayNanos
  /**
 */
        && Objects.equal(nonFatalStatusCodes, that.nonFatalStatusCodes);
   */

import com.google.common.base.Objects;

    this.nonFatalStatusCodes = ImmutableSet.copyOf(nonFatalStatusCodes);
  final Set<Code> nonFatalStatusCodes;
 */
    HedgingPolicy that = (HedgingPolicy) other;
    this.maxAttempts = maxAttempts;
   * The caller is supposed to have validated the arguments and handled throwing exception or
    }
 *

 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
import javax.annotation.concurrent.Immutable;
import com.google.common.collect.ImmutableSet;
    return maxAttempts == that.maxAttempts
        .add("hedgingDelayNanos", hedgingDelayNanos)
 * Copyright 2018 The gRPC Authors
}
 * Hedging policy data object.
 * you may not use this file except in compliance with the License.
