    super(retriedNameResolver);
 */
  public void start(Listener2 listener) {
    return retriedNameResolver;
 * Licensed under the Apache License, Version 2.0 (the "License");

  public void shutdown() {
 * See the License for the specific language governing permissions and

 *
  }
    @Override
      return status;
    return new RetryingNameResolver(

            args.getScheduledExecutorService(),
  private class RetryingListener extends Listener2 {
 * Copyright 2023 The gRPC Authors
    retryScheduler.reset();
  @Override
    this.syncContext = syncContext;
  @Override
/**
    public void onError(Status error) {
  private final SynchronizationContext syncContext;
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
  @VisibleForTesting
        retryScheduler.reset();
    this.retriedNameResolver = retriedNameResolver;

public final class RetryingNameResolver extends ForwardingNameResolver {
      SynchronizationContext syncContext) {
 *
      this.delegateListener = delegateListener;
package io.grpc.internal;
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      }

import io.grpc.NameResolver;
  /**
 * Unless required by applicable law or agreed to in writing, software
    // For migration, this might become conditional
    public Status onResult2(ResolutionResult resolutionResult) {
  class DelayedNameResolverRefresh implements Runnable {
   */
        args.getSynchronizationContext());
 * that supports calling {@link ResolutionResultListener}s with the outcome of each resolution.
 * limitations under the License.
    private Listener2 delegateListener;
            new ExponentialBackoffPolicy.Provider(),

        retriedNameResolver,

  private final RetryScheduler retryScheduler;
    }
import io.grpc.SynchronizationContext;
    RetryingListener(Listener2 delegateListener) {
  NameResolver getRetriedNameResolver() {
  }
  public static NameResolver wrap(NameResolver retriedNameResolver, Args args) {
        retryScheduler.schedule(new DelayedNameResolverRefresh());
  }
  private final NameResolver retriedNameResolver;

    public void run() {
  /**
   * Creates a new {@link RetryingNameResolver}.
 * <p>The {@link NameResolver} used with this
    @Override
      syncContext.execute(() -> retryScheduler.schedule(new DelayedNameResolverRefresh()));
/*
 * This wrapper class can add retry capability to any polling {@link NameResolver} implementation

 *
 */

   * Used to get the underlying {@link NameResolver} that is getting its failed attempts retried.
import io.grpc.Status;
      delegateListener.onError(error);
  @VisibleForTesting
   *
   */
    }

    this.retryScheduler = retryScheduler;
  }
        new BackoffPolicyRetryScheduler(
 *
  RetryingNameResolver(NameResolver retriedNameResolver, RetryScheduler retryScheduler,
   * @param retryScheduler Used to schedule the retry attempts.
      Status status = delegateListener.onResult2(resolutionResult);
    super.start(new RetryingListener(listener));
    }
  }
    @Override
    }
import com.google.common.annotations.VisibleForTesting;
   * @param retriedNameResolver A {@link NameResolver} that will have failed attempt retried.
 * You may obtain a copy of the License at
    public void onResult(ResolutionResult resolutionResult) {
}

      refresh();
            args.getSynchronizationContext()),

      syncContext.execute(() -> onResult2(resolutionResult));

 * you may not use this file except in compliance with the License.
    @Override
      } else {
    super.shutdown();
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
      if (status.isOk()) {
