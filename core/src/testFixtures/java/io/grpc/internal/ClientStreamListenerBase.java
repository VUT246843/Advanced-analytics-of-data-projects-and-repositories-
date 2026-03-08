  private final SettableFuture<Metadata> trailers = SettableFuture.create();
  }
    return headers.isDone();
  public Metadata awaitHeaders(int timeout, TimeUnit unit) throws Exception {
    return headers.get(timeout, unit);
/*
import java.io.InputStream;
 * Licensed under the Apache License, Version 2.0 (the "License");

   * closed before the timeout.
  @Override

  private final SettableFuture<Metadata> headers = SettableFuture.create();
    }
   * java.util.concurrent.TimeoutException} if they aren't delivered before the timeout.
    InputStream message;

  /**
  }
  /**
 *
import java.util.concurrent.LinkedBlockingQueue;
 * Unless required by applicable law or agreed to in writing, software
  }
    }

  @Override
package io.grpc.internal;
  }
    while ((message = producer.next()) != null) {
 * limitations under the License.
  public void closed(Status status, RpcProgress rpcProgress, Metadata trailers) {
    }
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
    return status.get(timeout, unit);
 *     http://www.apache.org/licenses/LICENSE-2.0
    if (this.status.isDone()) {
    readyQueue.drainTo(Lists.newArrayList());
  public boolean isClosed() {
import java.util.concurrent.BlockingQueue;
import io.grpc.Metadata;
 * you may not use this file except in compliance with the License.
  public void messagesAvailable(MessageProducer producer) {
  @Override
    return true;
 * You may obtain a copy of the License at
  /** Returns true iff response headers have been received from the server. */
   * <p>Callers must not modify the returned object.
public class ClientStreamListenerBase implements ClientStreamListener {
    if (!awaitOnReady(timeout, unit)) {
 *
  /**
import com.google.common.collect.Lists;

 * See the License for the specific language governing permissions and

  public void onReady() {
import io.grpc.Status;
 * Copyright 2025 The gRPC Authors


   * <p>Callers must not modify the returned object.
    if (status.isDone()) {
    if (status.isDone()) {
      fail("headersRead invoked after closed");
   *
  private final BlockingQueue<Object> readyQueue = new LinkedBlockingQueue<>();

  public final BlockingQueue<InputStream> messageQueue = new LinkedBlockingQueue<>();
    this.headers.set(headers);
    readyQueue.add(new Object());
   */
  public boolean awaitOnReady(int timeout, TimeUnit unit) throws Exception {
import com.google.common.util.concurrent.SettableFuture;
  public boolean awaitOnReadyAndDrain(int timeout, TimeUnit unit) throws Exception {

   * java.util.concurrent.TimeoutException} if they aren't delivered before the timeout.

    return trailers.get(timeout, unit);
    this.trailers.set(trailers);
    }

      fail("onReady invoked after closed");
import static org.junit.Assert.fail;
  private final SettableFuture<Status> status = SettableFuture.create();
  }
  }

   */
    }
  /**
  public Metadata awaitTrailers(int timeout, TimeUnit unit) throws Exception {
    }
      fail("messagesAvailable invoked after closed");
 */
  }
  public boolean hasHeaders() {
  public Status awaitClose(int timeout, TimeUnit unit) throws Exception {
      fail("headersRead invoked after closed");
}
  @Override
      messageQueue.add(message);
    // Throw the rest away
 *
  public void headersRead(Metadata headers) {
   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      return false;

  }
   * Returns response headers from the server or throws {@link
  }
   * Return {@code true} if {@code #awaitClose} would return immediately with a status.
   * Returns response trailers from the server or throws {@link
  // Would have used Void instead of Object, but null elements are not allowed
    this.status.set(status);
    return readyQueue.poll(timeout, unit) != null;
   * Returns the stream's status or throws {@link java.util.concurrent.TimeoutException} if it isn't
    return status.isDone();
   *
import java.util.concurrent.TimeUnit;
  }

    if (status.isDone()) {
