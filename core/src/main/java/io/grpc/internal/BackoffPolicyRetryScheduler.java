   */
  /**
   */


 * You may obtain a copy of the License at

   * Schedules a future retry operation. Only allows one retry to be scheduled at any given time.
        scheduledExecutorService);
      BackoffPolicyRetryScheduler.class.getName());
  public void reset() {
  private BackoffPolicy policy;

import java.util.logging.Level;
import io.grpc.SynchronizationContext.ScheduledHandle;
  }
 */
import java.util.concurrent.TimeUnit;
 * {@link SynchronizationContext}. At most one retry is scheduled at a time.
import java.util.logging.Logger;
    }
  @Override
 *
      SynchronizationContext syncContext) {
    }
      ScheduledExecutorService scheduledExecutorService,
  public void schedule(Runnable retryOperation) {
    syncContext.throwIfNotInThisSynchronizationContext();
      return;

    syncContext.throwIfNotInThisSynchronizationContext();

 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.internal;
 * Schedules a retry operation according to a {@link BackoffPolicy}. The retry is run within a
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
 */
  BackoffPolicyRetryScheduler(BackoffPolicy.Provider policyProvider,
import java.util.concurrent.ScheduledExecutorService;
    if (scheduledHandle != null && scheduledHandle.isPending()) {
      policy = policyProvider.get();
    // If a retry is already scheduled, take no further action.
 * Unless required by applicable law or agreed to in writing, software
      policy = null;
}
    this.scheduledExecutorService = scheduledExecutorService;
  private ScheduledHandle scheduledHandle;
  }
final class BackoffPolicyRetryScheduler implements RetryScheduler {
  @Override
  private final ScheduledExecutorService scheduledExecutorService;
    this.syncContext = syncContext;
  private final SynchronizationContext syncContext;

   * Resets the {@link BackoffPolicyRetryScheduler} and cancels any pending retry task. The policy
  private final BackoffPolicy.Provider policyProvider;
    long delayNanos = policy.nextBackoffNanos();
import io.grpc.SynchronizationContext;
 * limitations under the License.
    if (policy == null) {
 * Copyright 2023 The gRPC Authors
 *

  }
 *
    });
      if (scheduledHandle != null && scheduledHandle.isPending()) {
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
    logger.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", delayNanos);
/**
    syncContext.execute(() -> {
/*
   * will be cleared thus also resetting any state associated with it (e.g. a backoff multiplier).
    this.policyProvider = policyProvider;


 *     http://www.apache.org/licenses/LICENSE-2.0

      }
    scheduledHandle = syncContext.schedule(retryOperation, delayNanos, TimeUnit.NANOSECONDS,
  private static final Logger logger = Logger.getLogger(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        scheduledHandle.cancel();
