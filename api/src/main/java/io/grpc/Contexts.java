   * <p>This utility is expected to be used by {@link ServerInterceptor} implementations that need
      return null;
      }
    Context previous = context.attach();

  /**
 * Copyright 2015 The gRPC Authors
  public static <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
 * limitations under the License.
   * @param call used to send responses to client.
    }
public final class Contexts {

      ForwardingServerCallListener.SimpleForwardingServerCallListener<ReqT> {
      }
        context.detach(previous);
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1975")
      Context previous = context.attach();
      // just return CANCELLED.
    }

   *
    public void onReady() {
      // If fromThrowable could not determine a status, then
    }
          .withDescription(cancellationCause.getMessage())
      }

import java.util.concurrent.TimeoutException;
      }
 * See the License for the specific language governing permissions and
      return Status.CANCELLED.withDescription("io.grpc.Context was cancelled without error");
   * Make the provided {@link Context} {@link Context#current()} for the creation of a listener
  public static Status statusFromCancelled(Context context) {
    public void onMessage(ReqT message) {
  /**
    Status status = Status.fromThrowable(cancellationCause);
 * Unless required by applicable law or agreed to in writing, software
      } finally {
      } finally {
    }
        super.onCancel();
   * @return listener that will receive events in the scope of the provided context.
 * Licensed under the Apache License, Version 2.0 (the "License");

   */
  private static class ContextualizedServerCallListener<ReqT> extends
  private Contexts() {
 * You may obtain a copy of the License at
    @Override
}
   * to a received call and for all events received by that listener.
        context.detach(previous);
    } finally {
  }
 * you may not use this file except in compliance with the License.
          next.startCall(call, headers),
  }
    }
    }
    try {

      Context previous = context.attach();
    Throwable cancellationCause = context.cancellationCause();
    Preconditions.checkNotNull(context, "context must not be null");
    }
/**

      }
   *
 * distributed under the License is distributed on an "AS IS" BASIS,
      } finally {
   */
    @Override
        super.onHalfClose();
      Context previous = context.attach();
    if (cancellationCause instanceof TimeoutException) {
   * dispatching calls to the delegate and detaches them after the call completes.
        ServerCallHandler<ReqT, RespT> next) {
        && status.getCause() == cancellationCause) {
      } finally {
   * @param headers received from client.
  }
      super(delegate);
    public void onComplete() {
    }
      try {
          .withCause(cancellationCause);
      return Status.DEADLINE_EXCEEDED
    }
   * the client.

 */
   * Implementation of {@link io.grpc.ForwardingServerCallListener} that attaches a context before
          context);
    @Override
      try {
      this.context = context;
    public void onHalfClose() {
   * to augment the {@link Context} in which the application does work when receiving events from
    private final Context context;
      return Status.CANCELLED.withDescription("Context cancelled").withCause(cancellationCause);
    if (!context.isCancelled()) {
    @Override
 *
    if (Status.Code.UNKNOWN.equals(status.getCode())
   * is not cancelled.
      return new ContextualizedServerCallListener<>(
   * @param next handler used to create the listener to be wrapped.

        Metadata headers,
package io.grpc;
        super.onReady();
   */

/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    @Override
    public ContextualizedServerCallListener(ServerCall.Listener<ReqT> delegate, Context context) {
    public void onCancel() {
        context.detach(previous);
 *
        super.onComplete();
        super.onMessage(message);

      try {
 */
      try {
   * @param context to make {@link Context#current()}.
        context.detach(previous);
    if (cancellationCause == null) {
 *
      try {
 *     http://www.apache.org/licenses/LICENSE-2.0
    return status.withCause(cancellationCause);

 * Utility methods for working with {@link Context}s in GRPC.
import com.google.common.base.Preconditions;
      Context previous = context.attach();
  /**
        Context context,

      Context previous = context.attach();
        ServerCall<ReqT, RespT> call,
      } finally {
  }
      context.detach(previous);
    }
    }
        context.detach(previous);
   * Returns the {@link Status} of a cancelled context or {@code null} if the context
