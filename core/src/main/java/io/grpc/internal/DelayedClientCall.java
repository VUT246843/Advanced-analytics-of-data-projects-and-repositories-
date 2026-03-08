import java.util.ArrayList;
    public void onMessage(final RespT message) {
  @GuardedBy("this")
    if (passThrough) {
    Deadline contextDeadline = context.getDeadline();
      initialDeadlineMonitor.cancel(false);
      drainPendingCalls();
    @Override
    if (delayedListener != null) {
    initialDeadlineMonitor = scheduleDeadlineIfNeeded(scheduler, deadline);
import javax.annotation.Nullable;
public class DelayedClientCall<ReqT, RespT> extends ClientCall<ReqT, RespT> {
                String.format(
    this.callExecutor = checkNotNull(callExecutor, "callExecutor");
    CloseListenerRunnable(Listener<RespT> listener, Status status) {
      remainingNanos = contextDeadline.timeRemaining(NANOSECONDS);
  }
      }
    if (initialDeadlineMonitor != null) {
          // Since there were pendingCallbacks, we need to process them. To maintain ordering we
  }
  public final void halfClose() {
      }
    public void runInContext() {
   * Non-{@code null} iff start has been called. Used to assert methods are called in appropriate
    }

      this.realListener = listener;
          realCall.sendMessage(message);
  private void cancel(final Status status, boolean onlyCancelPendingCall) {
        listener = delayedListener = new DelayedListener<>(listener);
    synchronized (this) {
        listenerToClose = listener;
        }
      }
  }
  private void delayOrExecute(Runnable runnable) {
      return false;
 *     http://www.apache.org/licenses/LICENSE-2.0
      if (delayedListener == null) {
      public void run() {

      }
          long callTimeout = deadline.timeRemaining(TimeUnit.NANOSECONDS);
        public void runInContext() {
      // start() not yet called
  private DelayedListener<RespT> delayedListener;
          realCall.cancel(status.getDescription(), status.getCause());
 * Licensed under the Apache License, Version 2.0 (the "License");
    if (savedPassThrough) {
    }
    }
        }
          public void run() {
        setRealCall(noopCall);
/*

    this.realCall = realCall;

      delayOrExecute(new Runnable() {
          // TODO(ejona): exception handling
      }
            passThrough = true;
    private void delayOrExecute(Runnable runnable) {
        }

      }
   * call.
    synchronized (this) {
    return scheduler.schedule(new DeadlineExceededRunnable(), remainingNanos, NANOSECONDS);
        public void run() {
 */
      if (listenerToClose != null) {
import com.google.common.base.MoreObjects;
          buf.append(deadlineName);
    String deadlineName;
          }
 * distributed under the License is distributed on an "AS IS" BASIS,
    long remainingNanos;
      while (true) {
        return null;
  }

    void drainPendingCallbacks() {
  private final Context context;
   * Called to transition {@code passThrough} to {@code true}. This method is not safe to be called
  public final boolean isReady() {
    } else {
    context.run(() -> realCall.start(listener, savedStartHeaders));
          public void run() {
    cancel(status, false);
    public void sendMessage(Object message) {}
        realCall.halfClose();
  }
  }
        pendingRunnables = tmp;
      } else {
 *
    @Override

  public final Attributes getAttributes() {
    private final Listener<RespT> realListener;
          builder.append(" Explicit call timeout was not set.");
      @Override
            realListener.onHeaders(headers);
        public void run() {
    if (cause != null) {
    while (true) {
      internalStart(listenerToClose); // listener instance doesn't matter
        }
import static com.google.common.base.Preconditions.checkState;
    public void onClose(final Status status, final Metadata trailers) {
      delayOrExecute(new Runnable() {

        });
          pendingRunnables = null;

        // If listener == null, then start() will later call listener with 'error'
  }

      } else if (onlyCancelPendingCall) {
        toRun = pendingRunnables;
          }
        }
      ScheduledExecutorService scheduler, @Nullable Deadline deadline) {
import java.util.List;
            // itself.
  private ScheduledFuture<?> scheduleDeadlineIfNeeded(
 * limitations under the License.
        }
      }
        });
   * A timer to monitor the initial deadline. The timer must be cancelled on transition to the real
  // No need to synchronize; start() synchronization provides a happens-before

    } else if (contextDeadline != null) {
  }

            pendingCallbacks = null;
          delayedListener = this.delayedListener;
    }
        logger.fine(builder.toString());
  @Override
      assert !passThrough;

            new StringBuilder(

    }
    private List<Runnable> pendingCallbacks = new ArrayList<>();
        StringBuilder buf = new StringBuilder();
    synchronized (this) {
      synchronized (this) {
      runnable.run();
          builder.append(String.format(
      callExecutor.execute(new CloseListenerRunnable(listener, savedError));
      Executor callExecutor, ScheduledExecutorService scheduler, @Nullable Deadline deadline) {
      synchronized (this) {
    assert realCall != null;
          // Avoid calling listener while lock is held to prevent deadlocks.
    });
  };
  }
package io.grpc.internal;
  /**

  }
      delayOrExecute(new Runnable() {
        runnable.run();
  private final class CloseListenerRunnable extends ContextRunnable {
  protected DelayedClientCall(
            Status.DEADLINE_EXCEEDED.withDescription(buf.toString()),
      // If error != null, then cancel() has been called and was unable to close the listener
  private final Executor callExecutor;
  // If one argument is null, consider the other the "Before"
   */
      @Override
          @Override
      realCall.request(numMessages);
        startHeaders = headers;
    // Always returns {@code false}, since this is only used when the startup of the call fails.
import java.util.Locale;

 * <p>{@code ClientCall} itself doesn't require thread-safety. However, the state of {@code
        public void run() {
          // can't set passThrough=true until we run all pendingCallbacks, but new Runnables may be
    boolean delegateToRealCall = true;
    }

 * You may obtain a copy of the License at
  protected void callCancelled() {
    public DelayedListener(Listener<RespT> listener) {
      delayOrExecute(new Runnable() {
    } else if (a == null) {
          // added after we drop the lock. So we will have to re-check pendingCallbacks.
  private static final Logger logger = Logger.getLogger(DelayedClientCall.class.getName());
      return false;
      class DrainListenerRunnable extends ContextRunnable {

        if (remainingNanos < 0) {
      super(context);
        return;
    }
    }
   * multiple times; the caller must ensure it will only be called once, ever. {@code this} lock
    callCancelled();
    Listener<RespT> savedDelayedListener;
            // race between cancel() and realCall.start(). The realCall will handle deadline by
        passThrough = true;
  public final void request(final int numMessages) {
    public void halfClose() {}
    @Override
      status = status.withDescription("Call cancelled without message");
  private void drainPendingCalls() {

import io.grpc.Context;

        pendingRunnables.add(runnable);
import io.grpc.Attributes;
        }
        public void run() {
    }
  private List<Runnable> pendingRunnables = new ArrayList<>();
      }
    final Status status;
        realListener.onReady();
        @Override
        if (pendingRunnables.isEmpty()) {
  public final void setMessageCompression(final boolean enable) {
    checkState(this.listener == null, "already started");
    }
    } else {
    } else {
  private static final ClientCall<Object, Object> NOOP_CALL = new ClientCall<Object, Object>() {
    if (passThrough) {
    public void cancel(String message, Throwable cause) {}
  final ClientCall<ReqT, RespT> getRealCall() {
      if (realCall == null) {
  @Override
  private volatile boolean passThrough;
          buf.append("ClientCall started after ");
      savedError = error;
      this.listener = checkNotNull(listener, "listener");
          }
        return;
    runnable.run();
          toRun = pendingCallbacks;
  }
    @Override
  }
    }
        }
          buf.append(" was exceeded after ");
        toRun.clear();
    List<Runnable> toRun = new ArrayList<>();
        .add("realCall", realCall)
  }
      return;

    Metadata savedStartHeaders = this.startHeaders;
            /* onlyCancelPendingCall= */ true);

      return Attributes.EMPTY;
    }
        }
        delayOrExecute(new Runnable() {
      public void run() {
      if (!passThrough) {

          pendingCallbacks.add(runnable);
    } // else realCall.start() will be called by setCall
    }
   * Transfers all pending and future requests and mutations to the given call.
      remainingNanos = deadline.timeRemaining(NANOSECONDS);
    return realCall;
    @Override
  }
        error = status;
   */
        for (Runnable runnable : toRun) {
  /** {@code true} once realCall is valid and all pending calls have been drained. */
 * necessary.
          runnable.run();
  // Must hold {@code this} lock when setting.
}
  @Override
        delegateToRealCall = false;
      return false;
    @Override
  }
   *
  /**

        // passThrough=true until we run all pendingCalls, but new Runnables may be added after we
          realListener.onClose(status, trailers);
/**

        buf.append("s");
import io.grpc.Status;
 * DelayedCall} may be internally altered by different threads, thus internal synchronization is
    };
      status = status.withDescription(message);
    }
          buf.append(deadlineName);
  private ClientCall<ReqT, RespT> realCall;
      realCall.sendMessage(message);
        pendingRunnables = null;
        }
          passThrough = true;
      realCall.setMessageCompression(enable);
          public void run() {
      callExecutor.execute(new DrainListenerRunnable());
    @Override
        assert pendingRunnables.isEmpty();
import static java.util.concurrent.TimeUnit.NANOSECONDS;
    @GuardedBy("this")
  }
 *
            break;
import java.util.concurrent.ScheduledExecutorService;
    return a.isBefore(b);

    public boolean isReady() {
  // When this method returns, passThrough is guaranteed to be true
      }
    public void onHeaders(final Metadata headers) {
  public final Runnable setCall(ClientCall<ReqT, RespT> call) {

      for (Runnable runnable : toRun) {
    delayOrExecute(new Runnable() {
import io.grpc.Deadline;
  @Override
    public void request(int numMessages) {}
    } else {
      setRealCall(checkNotNull(call, "call"));
  }
        if (deadline == null) {
    Listener<RespT> listenerToClose = null;
      deadlineName = "CallOptions";
    @Override
      }
                    Locale.US,
  }
      return savedRealCall.getAttributes();
  public final void cancel(@Nullable final String message, @Nullable final Throwable cause) {

 *
    DelayedListener<RespT> delayedListener ;
      @Override

    }
        synchronized (this) {
    if (b == null) {
    if (deadline != null && isAbeforeB(deadline, contextDeadline)) {
    if (savedError != null) {
  public final void sendMessage(final ReqT message) {
 *
  @Nullable
      if (passThrough) {

  private boolean isAbeforeB(@Nullable Deadline a, @Nullable Deadline b) {
  private Listener<RespT> listener;
    }

        @Override
  @Override
      return null;
import io.grpc.Metadata;
    class DeadlineExceededRunnable implements Runnable {
            realListener.onMessage(message);
        delayOrExecute(new Runnable() {


      }
    if (passThrough) {
  @Override
            // We should not cancel the call if the realCall is set because there could be a
      savedRealCall = realCall;
    @Override
      this.status = status;
      }
        @Override
      if (passThrough) {
      final DelayedListener<RespT> listener = delayedListener;
  public final void start(Listener<RespT> listener, final Metadata headers) {
  private Status error;
        drainPendingCalls();
 * See the License for the specific language governing permissions and
    if (message != null) {
    @Override
              Locale.US, " Explicit call timeout was '%d' ns.", callTimeout));
    checkNotNull(headers, "headers");
      if (passThrough) {
    internalStart(savedDelayedListener);
      }
          List<Runnable> tmp = toRun;
    return new ContextRunnable(context) {
        callExecutor.execute(new CloseListenerRunnable(listenerToClose, status));
    assert !passThrough;
  @Override

        @SuppressWarnings("unchecked")
    checkState(this.realCall == null, "realCall already set to %s", this.realCall);
      }
    synchronized (this) {
    synchronized (this) {
        }
        return null;

    Status status = Status.CANCELLED;
   * <p>No-op if either this method or {@link #cancel} have already been called.
      savedDelayedListener = this.delayedListener;
   */
import java.util.concurrent.Executor;
            realListener.onReady();
      });
      }
      listener.onClose(status, new Metadata());
      List<Runnable> toRun = new ArrayList<>();
import java.util.logging.Level;
  @VisibleForTesting
    }
 * A call that queues requests before a real call is ready to be delegated to.
        } else {
  }
  /**
   * should not be held when calling this method.
  // When this method returns, passThrough is guaranteed to be true
        // Since there were pendingCalls, we need to process them. To maintain ordering we can't set
      toRun.clear();
    }
    public void onReady() {
  public String toString() {
  @GuardedBy("this")
  private void setRealCall(ClientCall<ReqT, RespT> realCall) {
 * you may not use this file except in compliance with the License.
   */
          @Override
        // Must not call transport while lock is held to prevent deadlocks.
    } else {
    public void start(Listener<Object> responseListener, Metadata headers) {}
  @Nullable
        @Override
      }

        realListener.onMessage(message);
import com.google.errorprone.annotations.concurrent.GuardedBy;

  private final ScheduledFuture<?> initialDeadlineMonitor;
    boolean savedPassThrough;
          if (pendingCallbacks.isEmpty()) {
import java.util.logging.Logger;
  }
    }
  private static final class DelayedListener<RespT> extends Listener<RespT> {
      if (realCall != null) {
        });

        ClientCall<ReqT, RespT> noopCall = (ClientCall<ReqT, RespT>) NOOP_CALL;
    checkNotNull(scheduler, "scheduler");
          buf.append("Deadline ");

import java.util.concurrent.ScheduledFuture;

        delayOrExecute(new Runnable() {
        // drop the lock. So we will have to re-check pendingCalls.
        .toString();
        cancel(
 * Copyright 2020 The gRPC Authors
    final Listener<RespT> listener;
      return realCall.isReady();
        long nanos = Math.abs(remainingNanos) % TimeUnit.SECONDS.toNanos(1);
        @Override
  @GuardedBy("this")

      });
    Status savedError;
  }
          realCall.setMessageCompression(enable);
        List<Runnable> tmp = toRun;
   * order, but also used if an error occurs before {@code realCall} is set.
      deadlineName = "Context";
    }
    private volatile boolean passThrough;
    @Override
    }
      }
      // If realCall != null, then either setCall() or cancel() has been called
    }
      this.listener = listener;
    context = Context.current();
        public void run() {

    }
          @Override
    if (savedRealCall != null) {
        @Override
    }
          return;
    }
          buf.append(" deadline was exceeded. Deadline has been exceeded for ");
      });
    } else {
      if (logger.isLoggable(Level.FINE)) {
 * Unless required by applicable law or agreed to in writing, software
 */

        realListener.onHeaders(headers);
      // If realCall != null, then either setCall() or cancel() has been called.
      } else {
    /* Cancels the call if deadline exceeded prior to the real call being set. */
  private Metadata startHeaders;


                    "Call timeout set to '%d' ns, due to context deadline.", remainingNanos));

          listener.drainPendingCallbacks();
    }
        buf.append(seconds);
        }
        // TODO(ejona): exception handling
          }
  /**
        buf.append(String.format(Locale.US, ".%09d", nanos));
    }
      }
      if (!savedPassThrough) {
    if (delegateToRealCall) {
    } else {
        } else {
      });
  @GuardedBy("this")
    }
    if (passThrough) {
          pendingCallbacks = tmp;
          realCall.request(numMessages);
          break;
      } else {
          super(context);
    this.startHeaders = null;
    return MoreObjects.toStringHelper(this)
    }
      delayOrExecute(new Runnable() {
import com.google.common.annotations.VisibleForTesting;
      });
import static com.google.common.base.Preconditions.checkNotNull;
    ClientCall<ReqT, RespT> savedRealCall;
      status = status.withCause(cause);
      return true;
   * Cancels the call unless {@code realCall} is set and {@code onlyCancelPendingCall} is true.
    } else {
        if (!passThrough) {
import java.util.concurrent.TimeUnit;
  /**
      public void runInContext() {
  @Override
      savedPassThrough = passThrough;
        long seconds = Math.abs(remainingNanos) / TimeUnit.SECONDS.toNanos(1);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        DrainListenerRunnable() {
  @Override
        }
      realCall.start(listener, headers);
  }
    }
   */
  private void internalStart(Listener<RespT> listener) {
        StringBuilder builder =
import io.grpc.ClientCall;
