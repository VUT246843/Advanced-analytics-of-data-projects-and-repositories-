 * distributed under the License is distributed on an "AS IS" BASIS,
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
   * {@link StreamObserver#onCompleted()} on the specified responseObserver.
}
      final CallStreamObserver<V> target) {
   */
          completed = true;
import java.util.Iterator;
        while (target.isReady() && source.hasNext()) {
          target.onCompleted();
    target.setOnReadyHandler(new FlowControllingOnReadyHandler());
    responseObserver.onNext(response);
   * @param target {@link CallStreamObserver} which accepts values from the source.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4694")
   * longer be used.
 */
      private boolean completed;

   * Copy the values of an {@link Iterable} to the target {@link CallStreamObserver} while properly



    Preconditions.checkNotNull(source, "source");
  /**
 *
        }
 * Utility functions for working with {@link StreamObserver} and it's common subclasses like
    responseObserver.onCompleted();
      CallStreamObserver<V> target) {
   * Copy the values of an {@link Iterator} to the target {@link CallStreamObserver} while properly
   */
 *
/**
   * @param target {@link CallStreamObserver} which accepts values from the source.
package io.grpc.stub;
/*
  // Prevent instantiation
   *
          target.onNext(source.next());
  /**
    copyWithFlowControl(source.iterator(), target);
  }
   * on servers it is safe to call inside the service method implementation.
   * longer be used.

   * </p>
 */
   * @param source of values expressed as an {@link Iterator}.

  }

 * Copyright 2015 The gRPC Authors
    Preconditions.checkNotNull(source, "source");
      @Override
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
  public static <V> void copyWithFlowControl(final Iterator<V> source,

      }
  private StreamObservers() { }
   *
  @Deprecated
 * you may not use this file except in compliance with the License.
   * @param source of values expressed as an {@link Iterable}.
        }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */
    final class FlowControllingOnReadyHandler implements Runnable {
 * Licensed under the Apache License, Version 2.0 (the "License");
   * </p>
    }
  public static <V> void copyWithFlowControl(final Iterable<V> source,
        if (!source.hasNext()) {
   *
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4694")
        }
  @Deprecated
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10957")
   * <p>For clients this method is safe to call inside {@link ClientResponseObserver#beforeStart},
public final class StreamObservers {
   * <p>For clients this method is safe to call inside {@link ClientResponseObserver#beforeStart},
 * Unless required by applicable law or agreed to in writing, software
   * accounting for outbound flow-control.  After calling this method, {@code target} should no
 * limitations under the License.
   *

import com.google.common.base.Preconditions;
          return;
 *

  /**
    Preconditions.checkNotNull(target, "target");

   * @deprecated Of questionable utility and generally not used.
   * Utility method to call {@link StreamObserver#onNext(Object)} and
  public static <T> void nextAndComplete(StreamObserver<T> responseObserver, T response) {
        if (completed) {
      public void run() {
 * {@link CallStreamObserver}.
import io.grpc.ExperimentalApi;
   * accounting for outbound flow-control.  After calling this method, {@code target} should no
   * on servers it is safe to call inside the service method implementation.
   * @deprecated Of questionable utility and generally not used.
