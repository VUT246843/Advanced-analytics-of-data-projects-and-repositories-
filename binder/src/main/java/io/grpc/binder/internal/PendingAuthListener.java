   * Android SDK 21.
      new AtomicReference<>(null);
package io.grpc.binder.internal;
    try {


      }
    @Nullable ServerCall.Listener<ReqT> delegate = delegateRef.get();

  }
  public void onHalfClose() {
  }
final class PendingAuthListener<ReqT, RespT> extends ServerCall.Listener<ReqT> {
    maybeRunPendingSteps();

import java.util.concurrent.atomic.AtomicReference;
  public void onMessage(ReqT message) {
   */
      ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
    // This section is synchronized so that no 2 threads may attempt to retrieve elements from the
  @Override
import io.grpc.Metadata;
}
import io.grpc.Status;

   */
      call.close(
    ServerCall.Listener<ReqT> delegate;
import io.grpc.ServerCall;
      new ConcurrentLinkedQueue<>();
  @Override
    synchronized (this) {
import javax.annotation.Nullable;
    pendingSteps.offer(delegate -> delegate.onMessage(message));
    }
  void startCall(
import java.util.concurrent.ConcurrentLinkedQueue;
  /**
  }



    void accept(ServerCall.Listener<ReqT> listener);

  public void onCancel() {
 * asynchronously advance the gRPC pending resolving a possibly asynchronous security policy check.
  private final AtomicReference<ServerCall.Listener<ReqT>> delegateRef =
  private final ConcurrentLinkedQueue<ListenerConsumer<ReqT>> pendingSteps =
   * complete. Otherwise, no-op and returns immediately.
    maybeRunPendingSteps();
 */
  }
      return;
        nextStep.accept(delegate);

    pendingSteps.offer(ServerCall.Listener::onReady);
  @Override
    maybeRunPendingSteps();
      return;
  private void maybeRunPendingSteps() {

    } catch (RuntimeException e) {
  public void onComplete() {
    pendingSteps.offer(ServerCall.Listener::onCancel);
 * A {@link ServerCall.Listener} that can be returned by a {@link io.grpc.ServerInterceptor} to

      while ((nextStep = pendingSteps.poll()) != null) {
  PendingAuthListener() {}
    pendingSteps.offer(ServerCall.Listener::onComplete);
import io.grpc.ServerCallHandler;
      delegate = next.startCall(call, headers);
/**
      ListenerConsumer<ReqT> nextStep;
  }
    if (delegate == null) {
  public void onReady() {
  }
  }
   * Runs any enqueued step in this ServerCall listener as long as the authorization check is
    }
    pendingSteps.offer(ServerCall.Listener::onHalfClose);
   * Similar to Java8's {@link java.util.function.Consumer}, but redeclared in order to support
    delegateRef.set(delegate);
    maybeRunPendingSteps();
    // queue in order but end up executing the steps out of order.
  private interface ListenerConsumer<ReqT> {
    }
          new Metadata());
  /**
  @Override
  @Override
    maybeRunPendingSteps();
          Status.INTERNAL
    maybeRunPendingSteps();
              .withDescription("Failed to start server call after authorization check"),
              .withCause(e)

  }
