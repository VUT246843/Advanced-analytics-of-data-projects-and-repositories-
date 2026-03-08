  public void awaitCompletion() throws Exception {
    }
    error = t;

    return firstValue;
  /**
  public void onNext(T value) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void onCompleted() {
import java.util.concurrent.CountDownLatch;
    firstValue = SettableFuture.create();
 *
  }
  private final CountDownLatch latch;
    if (!firstValue.isDone()) {
  private Throwable error;
 * Utility implementation of {@link StreamObserver} used in testing. Records all the observed

    return error;
   */
  private final SettableFuture<T> firstValue;
/**
    return Collections.unmodifiableList(results);
import java.util.concurrent.TimeUnit;
public class StreamRecorder<T> implements StreamObserver<T> {
   * Waits for the stream to terminate.
}
import com.google.common.util.concurrent.ListenableFuture;
  /**
    return latch.await(timeout, unit);
 * See the License for the specific language governing permissions and
   */
  /**

  private final List<T> results;

  public ListenableFuture<T> firstValue() {
  public static <T> StreamRecorder<T> create() {
      firstValue.setException(t);
 * @deprecated Not for public use
 * you may not use this file except in compliance with the License.

  /**
    latch.countDown();
    }
  public boolean awaitCompletion(int timeout, TimeUnit unit) throws Exception {
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void onError(Throwable t) {
   * Returns a {@link ListenableFuture} for the first value received from the stream. Useful
  }
 * distributed under the License is distributed on an "AS IS" BASIS,


  @Override
 *
  /**
  }
 * Unless required by applicable law or agreed to in writing, software
    results.add(value);
 * You may obtain a copy of the License at

@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1791")
  }
import io.grpc.stub.StreamObserver;
  }
   * Returns the current set of received values.
   * Creates a new recorder.
import javax.annotation.Nullable;
import java.util.ArrayList;
 */
   */
  private StreamRecorder() {
import java.util.List;
      firstValue.set(value);
import com.google.common.util.concurrent.SettableFuture;
   * Waits a fixed timeout for the stream to terminate.
   * Returns the stream terminating error.
@Deprecated

  }
    if (!firstValue.isDone()) {

package io.grpc.testing;
    }
   * for testing unary call patterns.
  }
    if (!firstValue.isDone()) {
  }
  @Nullable public Throwable getError() {
      firstValue.setException(new IllegalStateException("No first value provided"));
import io.grpc.ExperimentalApi;
   */
 * limitations under the License.
import java.util.Collections;

  }
 * values produced by the stream as well as any errors.
 * Copyright 2014 The gRPC Authors

    latch.countDown();
   */
    results = Collections.synchronizedList(new ArrayList<T>());
  @Override
 */
 *     http://www.apache.org/licenses/LICENSE-2.0

    latch.await();
  @Override
   */
  /**
    return new StreamRecorder<>();
  }

 *
  public List<T> getValues() {
/*
    latch = new CountDownLatch(1);
