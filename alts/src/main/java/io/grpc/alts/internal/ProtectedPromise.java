 */
 */
  }
  /**
   */
    if (awaitingPromises()) {
      if (successfulCount == expectedCount && doneAllocating) {


import io.grpc.Internal;
 * Once all frames have been successfully written (or any failed), all of the promises for the
   *
        return super.trySuccess(null);

  private boolean awaitingPromises() {

  }
   * @return {@code this} promise.
 * pending unprotected writes are notified.

 * distributed under the License is distributed on an "AS IS" BASIS,
   * successful until this method is called.
  }
}
public final class ProtectedPromise extends DefaultChannelPromise {
   */
    for (int i = 0; i < unprotectedPromises.size(); ++i) {
 * <p>NOTE: this code is based on code in Netty's {@code Http2CodecUtil}.
      unprotectedPromises.get(i).trySuccess(null);
      }
  /**
    }
    return false;
  /**
  }
import io.netty.util.concurrent.EventExecutor;
    return successfulCount + failureCount < expectedCount;
@Internal
  private int successfulCount;
    }
      if (failureCount == 1) {
   * <p>This method will NOT throw an {@link IllegalStateException} if called multiple times because
/**
   * @return {@code this} promise.
    return this;
        return super.setSuccess(null);
import static com.google.common.base.Preconditions.checkState;
    return this;
    if (awaitingPromises()) {
    super(channel, executor);
 *

 * limitations under the License.
  }
  }
  @Override
      // Multiple failure events can be processed without issue because this is an aggregation.

 * Licensed under the Apache License, Version 2.0 (the "License");
      ++failureCount;
    trySuccess(null);
import java.util.List;
      if (successfulCount == expectedCount) {
  public ChannelPromise setSuccess(Void unused) {
      unprotectedPromises.get(i).tryFailure(cause);
  private int expectedCount;
    if (!doneAllocating) {
 * You may obtain a copy of the License at
    return false;
   * Fail this object if it has not already been failed.
  private int failureCount;
import java.util.ArrayList;
        return super.tryFailure(cause);
      return true;
    for (int i = 0; i < unprotectedPromises.size(); ++i) {
   * overall success of the unprotected promises.
    tryFailure(cause);
   * complete.
  public ChannelPromise newPromise() {
 *
   *
  }
   * Allocate a new promise for the write of a protected frame. This will be used to aggregate the
      }
    }
 * many relationship between pending unprotected messages and the individual writes. Each protected
    return this;
   * Signify that no more {@link #newPromise()} allocations will be made. The aggregation can not be
   * that may be expected.
  public void addUnprotectedPromise(ChannelPromise promise) {

 * Copyright 2018 The gRPC Authors

      return true;
      doneAllocating = true;
    unprotectedPromises = new ArrayList<>(numUnprotectedPromises);
  @Override
  public boolean trySuccess(Void unused) {
package io.grpc.alts.internal;
        tryFailureInternal(cause);
  }
    expectedCount++;
  private final List<ChannelPromise> unprotectedPromises;
 *     http://www.apache.org/licenses/LICENSE-2.0
   *
    }

   */
        trySuccessInternal();
   */
  private boolean doneAllocating;

  private void trySuccessInternal() {
import io.netty.channel.Channel;
  @Override
 * Unless required by applicable law or agreed to in writing, software
      // Multiple success events can be processed without issue because this is an aggregation.
  private void tryFailureInternal(Throwable cause) {
  /**
 * Promise used when flushing the {@code pendingUnprotectedWrites} queue. It manages the many-to
      // TODO: We break the interface a bit here.
  }
  }
 * you may not use this file except in compliance with the License.
  }
 * See the License for the specific language governing permissions and
import io.netty.channel.ChannelPromise;
  public ChannelPromise doneAllocatingPromises() {
      }
   * Adds a promise for a pending unprotected write. This will be notified after all of the writes
 * frame will be written using the same instance of this promise and it will accumulate the results.
      ++successfulCount;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
  public ChannelPromise setFailure(Throwable cause) {
 *
      // TODO: We break the interface a bit here.

import io.netty.channel.DefaultChannelPromise;
    }
  @Override
    return this;
  public boolean tryFailure(Throwable cause) {
/*


        trySuccessInternal();
    unprotectedPromises.add(promise);
  public ProtectedPromise(Channel channel, EventExecutor executor, int numUnprotectedPromises) {
    checkState(!doneAllocating, "Done allocating. No more promises can be allocated.");
