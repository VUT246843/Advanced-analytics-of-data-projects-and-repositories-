        && this.maxBackoffNanos == that.maxBackoffNanos
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
        perAttemptRecvTimeoutNanos,
        && this.initialBackoffNanos == that.initialBackoffNanos
    RetryPolicy that = (RetryPolicy) other;
    }
  final Set<Code> retryableStatusCodes;
      double backoffMultiplier,
package io.grpc.internal;
      @Nonnull Set<Code> retryableStatusCodes) {
    return MoreObjects.toStringHelper(this)
        maxAttempts,
        .add("initialBackoffNanos", initialBackoffNanos)
  final long initialBackoffNanos;
  public boolean equals(Object other) {


        .add("perAttemptRecvTimeoutNanos", perAttemptRecvTimeoutNanos)
 */
    if (!(other instanceof RetryPolicy)) {
        && Objects.equal(this.retryableStatusCodes, that.retryableStatusCodes);
@Immutable
 * limitations under the License.
 *
   */
    this.backoffMultiplier = backoffMultiplier;
import com.google.common.base.MoreObjects;
import javax.annotation.Nullable;
   * The caller is supposed to have validated the arguments and handled throwing exception or
 * Retry policy data object.
        .add("retryableStatusCodes", retryableStatusCodes)
 * See the License for the specific language governing permissions and
  final double backoffMultiplier;

import io.grpc.Status.Code;
  @Nullable
final class RetryPolicy {
        .add("maxBackoffNanos", maxBackoffNanos)
import com.google.common.collect.ImmutableSet;
    this.retryableStatusCodes = ImmutableSet.copyOf(retryableStatusCodes);
  final long maxBackoffNanos;
      long initialBackoffNanos,
    this.maxBackoffNanos = maxBackoffNanos;
  public String toString() {
 *

  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
import com.google.common.base.Objects;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    this.maxAttempts = maxAttempts;
        .toString();
        maxBackoffNanos,
 * you may not use this file except in compliance with the License.

  }
        retryableStatusCodes);
  /**
 *
  @Override
/*
   * logging warnings already, so we avoid repeating args check here.
        && Objects.equal(this.perAttemptRecvTimeoutNanos, that.perAttemptRecvTimeoutNanos)
      @Nullable Long perAttemptRecvTimeoutNanos,
  public int hashCode() {
 * distributed under the License is distributed on an "AS IS" BASIS,
        initialBackoffNanos,
import javax.annotation.Nonnull;
    this.initialBackoffNanos = initialBackoffNanos;
    this.perAttemptRecvTimeoutNanos = perAttemptRecvTimeoutNanos;
  }
    return this.maxAttempts == that.maxAttempts
        backoffMultiplier,
        .add("maxAttempts", maxAttempts)
  @Override
import java.util.Set;
/**
 * Copyright 2018 The gRPC Authors
      int maxAttempts,
import javax.annotation.concurrent.Immutable;

}
    return Objects.hashCode(

  final int maxAttempts;
  final Long perAttemptRecvTimeoutNanos;
        && Double.compare(this.backoffMultiplier, that.backoffMultiplier) == 0
  RetryPolicy(
        .add("backoffMultiplier", backoffMultiplier)
      return false;
  }
      long maxBackoffNanos,
