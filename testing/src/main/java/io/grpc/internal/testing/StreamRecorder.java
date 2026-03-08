 * distributed under the License is distributed on an "AS IS" BASIS,

    return Collections.unmodifiableList(results);
 *     http://www.apache.org/licenses/LICENSE-2.0
    results = Collections.synchronizedList(new ArrayList<T>());
    latch = new CountDownLatch(1);
  /**
  private final SettableFuture<T> firstValue;
  }

    results.add(value);
 */
public class StreamRecorder<T> implements StreamObserver<T> {
  private Throwable error;

  public void awaitCompletion() throws Exception {
import java.util.concurrent.TimeUnit;
   * Waits for the stream to terminate.
   * Creates a new recorder.
   */
  private StreamRecorder() {
    return firstValue;
  private final List<T> results;
  public boolean awaitCompletion(int timeout, TimeUnit unit) throws Exception {
    if (!firstValue.isDone()) {
  /**
  }
 * Utility implementation of {@link StreamObserver} used in testing. Records all the observed
    if (!firstValue.isDone()) {
    }

    latch.await();
import java.util.Collections;
  public ListenableFuture<T> firstValue() {
import io.grpc.stub.StreamObserver;
  }
  /**
  private final CountDownLatch latch;
  }
 * See the License for the specific language governing permissions and
    return error;

 *
  /**

   * for testing unary call patterns.

  @Override
import com.google.common.util.concurrent.ListenableFuture;
  }
   * Returns the stream terminating error.
  }

   */
  public void onNext(T value) {
    error = t;
import com.google.common.util.concurrent.SettableFuture;
    }
/*
  /**
    latch.countDown();
    return latch.await(timeout, unit);
  }
    return new StreamRecorder<>();
   */
  }

import javax.annotation.Nullable;
 * You may obtain a copy of the License at
 *
  @Override
    if (!firstValue.isDone()) {
   * Returns a {@link ListenableFuture} for the first value received from the stream. Useful

  public void onCompleted() {
  public List<T> getValues() {

    firstValue = SettableFuture.create();
  }

      firstValue.setException(new IllegalStateException("No first value provided"));
import java.util.ArrayList;
  @Nullable public Throwable getError() {
   */
  /**
   */
 *
      firstValue.set(value);
 * Copyright 2014 The gRPC Authors
  public static <T> StreamRecorder<T> create() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.List;
 * values produced by the stream as well as any errors.
}
   * Waits a fixed timeout for the stream to terminate.
 */
/**
  public void onError(Throwable t) {
   */
  }

   * Returns the current set of received values.
      firstValue.setException(t);
  @Override
 * Unless required by applicable law or agreed to in writing, software

 * limitations under the License.
    latch.countDown();
package io.grpc.internal.testing;
    }
import java.util.concurrent.CountDownLatch;
