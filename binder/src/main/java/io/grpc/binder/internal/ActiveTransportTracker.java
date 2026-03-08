    if (maybeTerminationListener != null) {
  ActiveTransportTracker(ServerListener delegate, Runnable terminationListener) {
   * @param delegate the original server listener that this object decorates. Usually passed to
    // Executed outside of the lock. See "untrack()" above.
    // minimize the possibility of deadlocks.
   *     {@link BinderServer#start(ServerListener)}.
      maybeTerminationListener = getListenerIfTerminated();
    synchronized (this) {
   */

  }
      checkState(!shutdown, "Illegal transportCreated() after serverShutdown()");
  private final ServerListener delegate;
  private final class TrackedTransportListener implements ServerTransportListener {
    // Prefer running the listener outside of the synchronization lock to release it sooner, since

import io.grpc.Attributes;
      activeTransportCount--;
  }
    // We may be able to shutdown immediately if there are no active transports.
    }
    }
      delegate.streamCreated(stream, method, headers);
      this.delegate = delegate;
    delegate.serverShutdown();
    public void streamCreated(ServerStream stream, String method, Metadata headers) {
    }
import io.grpc.internal.ServerStream;
   */
  public void serverShutdown() {
    TrackedTransportListener(ServerTransportListener delegate) {
import io.grpc.internal.ServerTransport;
  private void untrack() {
    @Override


 */
import io.grpc.Metadata;
    }
    }
    }
    this.terminationListener = terminationListener;
    public Attributes transportReady(Attributes attributes) {
import io.grpc.internal.ServerTransportListener;
    synchronized (this) {
    return new TrackedTransportListener(originalListener);
      maybeTerminationListener.run();
  }
  public ServerTransportListener transportCreated(ServerTransport transport) {
  private Runnable getListenerIfTerminated() {
  @GuardedBy("this")

    return (shutdown && activeTransportCount == 0) ? terminationListener : null;
    public void transportTerminated() {
    // we don't know how the callback is implemented nor how long it will take. This should

  }
  }
      shutdown = true;
final class ActiveTransportTracker implements ServerListener {
/**

  private boolean shutdown = false;
   *     #serverShutdown()} AND the last active transport is terminated.
   * @param terminationListener invoked only once the server has started shutdown ({@link
    //

package io.grpc.binder.internal;
  }
      maybeTerminationListener = getListenerIfTerminated();
  @Override
   * transport terminates.
 * Runnable} only once all transports are terminated.
    this.delegate = delegate;

    if (maybeTerminationListener != null) {
import com.google.errorprone.annotations.concurrent.GuardedBy;
  /**


    synchronized (this) {
    Runnable maybeTerminationListener;
    }
  private int activeTransportCount = 0;
  @Override
      activeTransportCount++;
import io.grpc.internal.ServerListener;
  @GuardedBy("this")
    }

}
    }
    @Override
  /**
    ServerTransportListener originalListener = delegate.transportCreated(transport);
    private final ServerTransportListener delegate;
import static com.google.common.base.Preconditions.checkState;
      delegate.transportTerminated();

   * Wraps a {@link ServerTransportListener}, unregistering it from the parent tracker once the
      untrack();
    @Override
  @GuardedBy("this")
    Runnable maybeTerminationListener;
  private final Runnable terminationListener;
      return delegate.transportReady(attributes);

 * Tracks which {@link BinderServerTransport} are currently active and allows invoking a {@link
      maybeTerminationListener.run();

