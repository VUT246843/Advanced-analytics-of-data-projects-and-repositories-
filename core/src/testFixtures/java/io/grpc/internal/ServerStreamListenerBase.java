 * See the License for the specific language governing permissions and
  @Override
    return halfClosedLatch.await(timeout, unit);
  }
 */
    }
  public void closed(Status status) {
  public boolean awaitOnReady(int timeout, TimeUnit unit) throws Exception {
public class ServerStreamListenerBase implements ServerStreamListener {

  }
 * limitations under the License.
package io.grpc.internal;

    }
  }
import com.google.common.util.concurrent.SettableFuture;
    halfClosedLatch.countDown();
    readyQueue.drainTo(Lists.newArrayList());
import java.util.concurrent.LinkedBlockingQueue;
}
import java.util.concurrent.TimeUnit;
    if (this.status.isDone()) {

    }
    return status.get(timeout, unit);
import static org.junit.Assert.fail;
 */

  public void onReady() {
      messageQueue.add(message);
import java.util.concurrent.BlockingQueue;
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override

import java.io.InputStream;

/*

  public void messagesAvailable(MessageProducer producer) {
  public void halfClosed() {
 * Unless required by applicable law or agreed to in writing, software
      fail("onReady invoked after closed");

    }
    // Throw the rest away
    if (status.isDone()) {
  // Would have used Void instead of Object, but null elements are not allowed

      return false;
    readyQueue.add(new Object());
  private final SettableFuture<Status> status = SettableFuture.create();
 * Copyright 2025 The gRPC Authors
    if (!awaitOnReady(timeout, unit)) {
    this.status.set(status);
  @Override
    }
    if (status.isDone()) {
  @Override
    while ((message = producer.next()) != null) {
    if (status.isDone()) {
    return true;
  public boolean isHalfClosed() {
    return halfClosedLatch.getCount() == 0;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * A {@link ServerStreamListener} that helps you write blocking unit tests.
  private final CountDownLatch halfClosedLatch = new CountDownLatch(1);
  }


import com.google.common.collect.Lists;
 * you may not use this file except in compliance with the License.
  public boolean awaitHalfClosed(int timeout, TimeUnit unit) throws Exception {
  public boolean awaitOnReadyAndDrain(int timeout, TimeUnit unit) throws Exception {
 * Licensed under the Apache License, Version 2.0 (the "License");
 *

import java.util.concurrent.CountDownLatch;
    InputStream message;
  }
  public Status awaitClose(int timeout, TimeUnit unit) throws Exception {
  public final BlockingQueue<InputStream> messageQueue = new LinkedBlockingQueue<>();
 * You may obtain a copy of the License at
    }
  private final BlockingQueue<Object> readyQueue = new LinkedBlockingQueue<>();
  }
      fail("messagesAvailable invoked after closed");
      fail("halfClosed invoked after closed");
 *
import io.grpc.Status;
  }
/**
 * distributed under the License is distributed on an "AS IS" BASIS,
    return readyQueue.poll(timeout, unit) != null;
      fail("closed invoked more than once");

  }
  }
