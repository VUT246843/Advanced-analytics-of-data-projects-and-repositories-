import javax.annotation.concurrent.NotThreadSafe;
   */
    verify(!doneWriting);
     * Places a {@code SessionResp} message in the {@code responses} queue, or an {@code
      // should not be called again.

      // A ConnectionClosedException is thrown by getResultOrThrow when reader calls its
    this.writer = writer;
   *     onCompleted} method.
    checkNotNull(serviceStub);
      doneReading = true;
import static java.util.concurrent.TimeUnit.SECONDS;
  }
  }
   * @return the {@code SessionResp} message received from the S2A server.
  public boolean isClosed() {
      if (exception != null) {

    }
      // onCompleted method. The close method is called to also close the writer, and then the
  private static final Logger logger = Logger.getLogger(S2AStub.class.getName());
  }
import static com.google.common.base.Preconditions.checkNotNull;
      this.throwable = throwable;

  private final BlockingQueue<Result> responses = new ArrayBlockingQueue<>(10);
  public SessionResp send(SessionReq req) throws IOException, InterruptedException {
  private StreamObserver<SessionReq> writer;
    try {
 * Unless required by applicable law or agreed to in writing, software
    if (writer != null) {
  private S2AStub(S2AServiceGrpc.S2AServiceStub serviceStub) {

      } else {
    if (!responses.isEmpty()) {
    }
  private class Reader implements StreamObserver<SessionResp> {
    if (doneWriting && doneReading) {
  public static S2AStub newInstance(S2AServiceGrpc.S2AServiceStub serviceStub) {


  @VisibleForTesting
      return new Result(Optional.of(response), Optional.empty());
 * Copyright 2024 The gRPC Authors
    private final Optional<Throwable> throwable;
              .withDeadlineAfter(deadlineSeconds, SECONDS)
    if (writer == null) {
        if (throwable.get() instanceof ConnectionClosedException) {
  @Override
     * Places a {@code Throwable} in the {@code responses} queue.
 * limitations under the License.

  }
      writer =
import java.util.logging.Logger;
     * IOException} if reading is complete.
      IOException exception = null;
    return reader;
              new ConnectionClosedException("Reading from the S2A is complete.")));
    }
    /**
import com.google.common.annotations.VisibleForTesting;
      responses.add(Result.createWithResponse(resp));
   *
    return new S2AStub(serviceStub);
    public void onError(Throwable t) {
      writer.onCompleted();
        responses.take().getResultOrThrow();
import java.util.Optional;
   * @throws IOException if an unexpected response is received, or if the {@code reader} or {@code
     */
import static com.google.common.base.Verify.verify;
  }
     *
     * @param t the {@code Throwable} caught when reading the stream to the S2A handshaker module.
    doneWriting = true;

import com.google.s2a.proto.v2.SessionResp;
  private S2AStub(S2AServiceGrpc.S2AServiceStub serviceStub, long deadlineSeconds) {
      responses.add(
  }
   * Sends a request and returns the response. Caller must wait until this method executes prior to
    }
    private Result(Optional<SessionResp> response, Optional<Throwable> throwable) {
      responses.add(Result.createWithThrowable(t));
     * @param resp the {@code SessionResp} message received from the S2A handshaker module.
  private boolean doneReading = false;
            "Received an unexpected response from a host at the S2A's address. The S2A might be"
 *
    return new S2AStub(writer);
    public void onCompleted() {
  }
     */
     * {@code responses} queue.
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
  }
    /**
                + " unavailable.", exception);
    } catch (ConnectionClosedException e) {
  @VisibleForTesting
    if (doneWriting && doneReading) {
  @VisibleForTesting
    try {
   * be called again, and both {@code reader} and {@code writer} are closed.
    }
    this.deadlineSeconds = deadlineSeconds;
  private static final class Result {
     * Sets {@code doneReading} to true, and places a {@code ConnectionClosedException} in the
     */
        throw new IOException("Received an unexpected response from a host at the S2A's address.");
    } catch (RuntimeException e) {
@NotThreadSafe
      // ConnectionClosedException is re-thrown in order to indicate to the caller that send
      logger.log(Level.INFO, "Reading from the S2A is complete.");
      S2AServiceGrpc.S2AServiceStub serviceStub, long deadlineSeconds) {
    checkNotNull(serviceStub);
          Result.createWithThrowable(
import com.google.s2a.proto.v2.SessionReq;

    private final Optional<SessionResp> response;
      throw new ConnectionClosedException("Stream to the S2A is closed.");
    static Result createWithThrowable(Throwable throwable) {
          serviceStub
  static S2AStub newInstanceForTesting(StreamObserver<SessionReq> writer) {
    }


import io.grpc.stub.StreamObserver;
          throw exception;
          throw new IOException(throwable.get());
  private S2AStub(StreamObserver<SessionReq> writer) {
              .withWaitForReady()
    }
      checkArgument(response.isPresent() != throwable.isPresent());
    }


      writer.onNext(req);
import java.util.concurrent.BlockingQueue;
package io.grpc.s2a.internal.handshaker;
      close();
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.concurrent.ArrayBlockingQueue;
      } catch (IOException e) {


   * @throws ConnectionClosedException if {@code reader} or {@code writer} calls their {@code
/*
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    @Override
      verify(response.isPresent());
    SessionResp getResultOrThrow() throws IOException {
  private S2AServiceGrpc.S2AServiceStub serviceStub;
    static Result createWithResponse(SessionResp response) {
  }
    doneReading = true;
    @Override
        throw new IOException(
   *     writer} calls their {@code onError} method.
  /** Create a new writer if the writer is null. */
      return responses.take().getResultOrThrow();
import java.io.IOException;
    return isClosed;
      return new Result(Optional.empty(), Optional.of(throwable));
      try {
  }

    return new S2AStub(serviceStub, deadlineSeconds);
    }
    }
        exception = e;
  }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
              .setUpSession(reader);
      }
      return response.get();
        }
  @VisibleForTesting
    }

  }
import com.google.s2a.proto.v2.S2AServiceGrpc;
  @VisibleForTesting
    }
   * calling it again. If this method throws {@code ConnectionClosedException}, then it should not
        } else {
          ConnectionClosedException exception = (ConnectionClosedException) throwable.get();
      throw e;
    isClosed = true;
      logger.log(Level.INFO, "Stream to the S2A is closed.");
  private long deadlineSeconds = HANDSHAKE_RPC_DEADLINE_SECS;
import java.util.logging.Level;
      this.response = response;
    @Override
}

  private boolean doneWriting = false;
    /**
  @SuppressWarnings("CheckReturnValue")
     *
    createWriterIfNull();
  StreamObserver<SessionResp> getReader() {



      }
      verify(!doneReading);
  private static final long HANDSHAKE_RPC_DEADLINE_SECS = 20;

public class S2AStub implements AutoCloseable {
      }
    this.serviceStub = serviceStub;
  BlockingQueue<Result> getResponses() {
    checkNotNull(writer);
    public void onNext(SessionResp resp) {
 *     http://www.apache.org/licenses/LICENSE-2.0

  private void createWriterIfNull() {
  public void close() {
 *
      responses.clear();
    }
 * See the License for the specific language governing permissions and
    }
  static S2AStub newInstanceWithDeadline(
    return responses;
/** Reads and writes messages to and from the S2A. */
    /** Throws {@code throwable} if present, and returns {@code response} otherwise. */
  }
 */
import static com.google.common.base.Preconditions.checkArgument;
      if (throwable.isPresent()) {
 *
      return;
      responses.add(Result.createWithThrowable(e));
      writer.onError(e);
  /**
    this.serviceStub = serviceStub;
    checkArgument(deadlineSeconds > 0);
  private final StreamObserver<SessionResp> reader = new Reader();
   * @param req the {@code SessionReq} message to be sent to the S2A server.
  private boolean isClosed = false;
