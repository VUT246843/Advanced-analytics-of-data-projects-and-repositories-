 *
    private final String info;
    if (writer != null) {
    this.writer = writer;
  private void maybeThrowIoException() throws IOException {
  /** Close the connection. */

    return reader;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

/*
  /** Send a handshaker request and return the handshaker response. */
    public void onError(Throwable t) {
  private final HandshakerServiceStub serviceStub;
}
    }
    }
 * Copyright 2018 The gRPC Authors
  }
    serviceStub = null;
    @Override
      // Trigger the release of any blocked send.
    }
    if (result.isPresent()) {
  public void close() {

    public void onCompleted() {
    }
      }

    }
    writer.onNext(req);
/** An interface to the ALTS handshaker service. */
    createWriterIfNull();
  }
  @VisibleForTesting
      return result.get();
 */
    }
      AltsHandshakerStub.this.exceptionMessage.compareAndSet(
      this.info = info;
    @Override

  public HandshakerResp send(HandshakerReq req) throws InterruptedException, IOException {
    if (!responseQueue.isEmpty()) {
  }
  AltsHandshakerStub() {
        AltsHandshakerStub.this.close();
      new ArrayBlockingQueue<>(1);
            null, new ThrowableInfo(e, "Received an unexpected response."));
import java.io.IOException;

  private static class ThrowableInfo {
    this.serviceStub = serviceStub;
  private class Reader implements StreamObserver<HandshakerResp> {
  AltsHandshakerStub(StreamObserver<HandshakerReq> writer) {
    Optional<HandshakerResp> result = responseQueue.take();


 * limitations under the License.
    }
    public void onNext(HandshakerResp resp) {
class AltsHandshakerStub {
  private final AtomicReference<ThrowableInfo> exceptionMessage = new AtomicReference<>();
    /** Receive the closing message from the server. */
import static java.util.concurrent.TimeUnit.SECONDS;
  }
    if (exceptionMessage.get() != null) {

import io.grpc.alts.internal.HandshakerServiceGrpc.HandshakerServiceStub;
      writer =

        AltsHandshakerStub.this.responseQueue.add(Optional.of(resp));
    }
  }
 * Unless required by applicable law or agreed to in writing, software
import com.google.common.base.Optional;
  AltsHandshakerStub(HandshakerServiceStub serviceStub) {

      this.throwable = throwable;
    private ThrowableInfo(Throwable throwable, String info) {
      AltsHandshakerStub.this.responseQueue.offer(result);
    maybeThrowIoException();

    }
  }
  private StreamObserver<HandshakerReq> writer;
  private final ArrayBlockingQueue<Optional<HandshakerResp>> responseQueue =
        AltsHandshakerStub.this.exceptionMessage.compareAndSet(
      } catch (IllegalStateException e) {
 * You may obtain a copy of the License at
import java.util.concurrent.atomic.AtomicReference;

  /** Throw exception if there is an outstanding exception. */


          serviceStub.withDeadlineAfter(HANDSHAKE_RPC_DEADLINE_SECS, SECONDS).doHandshake(reader);
          null, new ThrowableInfo(null, "Response stream closed."));
  }
    /** Receive a handshaker response from the server. */
  /** Create a new writer if the writer is null. */
    } else {
      throw new IOException("Received an unexpected response.");
    if (writer == null) {

 * distributed under the License is distributed on an "AS IS" BASIS,
  }
      throw new IOException(exceptionMessage.get().info, exceptionMessage.get().throwable);
          null, new ThrowableInfo(t, "Received a terminating error."));
  }
    @Override

      AltsHandshakerStub.this.exceptionMessage.compareAndSet(

package io.grpc.alts.internal;
  private static final long HANDSHAKE_RPC_DEADLINE_SECS = 20;
      // Trigger the release of any blocked send.
  StreamObserver<HandshakerResp> getReaderForTest() {
 * you may not use this file except in compliance with the License.
      throw new IOException(exceptionMessage.get().info, exceptionMessage.get().throwable);
  @VisibleForTesting
    /** Receive an error from the server. */
 * See the License for the specific language governing permissions and

      Optional<HandshakerResp> result = Optional.absent();
 *
    }
    serviceStub = null;
 *
  }
      try {
 * Licensed under the Apache License, Version 2.0 (the "License");

import com.google.common.annotations.VisibleForTesting;
    private final Throwable throwable;
  private void createWriterIfNull() {
      AltsHandshakerStub.this.responseQueue.offer(result);
import java.util.concurrent.ArrayBlockingQueue;

      throw new IOException("No handshaker response received");
    if (exceptionMessage.get() != null) {
      Optional<HandshakerResp> result = Optional.absent();
  private final StreamObserver<HandshakerResp> reader = new Reader();
 *     http://www.apache.org/licenses/LICENSE-2.0
  @VisibleForTesting
      writer.onCompleted();
import io.grpc.stub.StreamObserver;
