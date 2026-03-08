  }
     * When {@code shutdownStatus != null && !hasPendingStreams()}, then the transport is considered
    public void cancel(Status reason) {
        // User code provided authority takes precedence over the LB provided one; this will be
      PickResult pickResult) {
        if (callOptions.getExecutor() != null) {
          reportTransportTerminated = null;

  }
          public void run() {
    }
          }
    }
import com.google.errorprone.annotations.concurrent.GuardedBy;
    }
 * thus the delayed transport stops owning the stream.
          executor = callOptions.getExecutor();
        synchronized (lock) {
import com.google.common.annotations.VisibleForTesting;
      pickerState = pickerState.withPicker(picker);
          // before stream.start().
          method, headers, callOptions, new PickDetailsConsumerImpl(tracers));
 *

        }
      return pendingStreams.size();
        }
        // (which would shutdown the transports and LoadBalancer) because the gap should be shorter

      if (picker == null || !hasPendingStreams()) {
  /**
  private PendingStream createPendingStream(PickSubchannelArgs args, ClientStreamTracer[] tracers,
    private final PickSubchannelArgs args;
      ClientStream realStream;
  }
      }
 * you may not use this file except in compliance with the License.
  private volatile PickerState pickerState = new PickerState(null, null);
 * limitations under the License.
import io.grpc.InternalChannelz.SocketStats;
        }
        stream.lastPickStatus = pickResult.getStatus();
    private volatile Status lastPickStatus;
  public final Runnable start(final Listener listener) {
        return;
      //   - Streams may have been cancelled, which may turn pendingStreams into emptiness.
    public PickerState withShutdownStatus(Status newShutdownStatus) {
     * moved to idle.
  @Override
   * Shuts down this transport and cancels all streams that it owns, hence immediately terminates
        }
  }
  }
    /**
        // been called on the delayed stream.
        pendingStreams = Collections.emptyList();
    try {
   */
   */
     */
package io.grpc.internal;
   * If a {@link SubchannelPicker} is being, or has been provided via {@link #reprocess}, the last
      } finally {
  @GuardedBy("lock")
   * considered different pickers) as soon as possible.
import io.grpc.SynchronizationContext;
          insight.appendKeyValue("Last Pick Failure", status);
    }
    if (savedReportTransportTerminated != null) {
   * picker will be consulted.
    private final ClientStreamTracer[] tracers;
   */

              callOptions.isWaitForReady());
      super("connecting_and_lb");
      }
   * Creates a new delayed transport.
          PickerState newerState = pickerState;
    @Override
      reportTransportTerminated = null;
          @Override
   * when {@link #reprocess} is called. The delayed transport will be terminated when there is no
        if (state.lastPicker != null) {
      if (args.getCallOptions().isWaitForReady()) {
    @Override
        }
    private PendingStream(PickSubchannelArgs args, ClientStreamTracer[] tracers) {

      };
   *
    synchronized (lock) {
          ClientTransport transport = GrpcUtil.getTransportFromPickResult(pickResult,
      syncContext.drain();
        });
  }
     */
}
        public void run() {

      streamTracer.createPendingStream();
        Status status = lastPickStatus;
   *        SynchronizationContext.
            ClientStream stream = transport.newStream(
          listener.transportTerminated();
  /**
  @Override
        }
          state = newerState;
    }
        context.detach(origContext);
          executor.execute(runnable);
      Context origContext = context.attach();
      }
    // shutdown().

        }
  /**
      MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions,

      if (!pendingStreams.isEmpty()) {
      }
        // There may be a brief gap between delayed transport clearing in-use state, and first real
    }
    PendingStream pendingStream = new PendingStream(args, tracers);
            }
 *
        realStream.setAuthority(authorityOverride);
  private final Object lock = new Object();
   *
    syncContext.drain();
        Runnable runnable = stream.setStream(
   * more buffered streams.
        // override. We must call the real stream directly because stream.start() has likely already
  }
   * this transport.
  @Override
      syncContext.executeLater(reportTransportInUse);
      if (authorityOverride != null) {

    final SubchannelPicker lastPicker;
        public void run() {
final class DelayedClientTransport implements ManagedClientTransport {

            return stream;
      if (transport != null) {
        return;
      super.appendTimeoutInsight(insight);
  final void reprocess(@Nullable SubchannelPicker picker) {
    synchronized (lock) {
import io.grpc.CallOptions;
/*
   * @param syncContext all listener callbacks of the delayed transport will be run from this
 * transport for each pending stream.
        // This picker's conclusion is "buffer".  If there hasn't been a newer picker set (possible
              reportTransportTerminated = null;
  public final void shutdownNow(Status status) {
    }
  @Override
      };
        @Override

      }
      // Because delayed transport is long-lived, we take this opportunity to down-size the
    @Nullable
    return pendingStream;
  @Override
        // transport starting streams and setting in-use state.  During the gap the whole channel's
          // User code provided authority takes precedence over the LB provided one.
import io.grpc.InternalLogId;

            return createPendingStream(args, tracers, pickResult);
      try {
   * <p>Otherwise, if the delayed transport is not shutdown, then a {@link PendingStream} is
    protected void onEarlyCancellation(Status reason) {
    @Nullable
      }
    return null;

        // overwritten by an enqueud call from ClientCallImpl if the application sets an authority
import io.grpc.Metadata;
   * pick is successful, otherwise keep it pending.

      return new PickerState(this.lastPicker, newShutdownStatus);
import javax.annotation.Nonnull;
    if (getPendingStreamsCount() == 1) {
      for (PendingStream stream : toRemove) {
        if (status != null && !status.isOk()) {
   * schedule tasks on syncContext.
    for (ClientStreamTracer streamTracer : tracers) {
          pickResult = state.lastPicker.pickSubchannel(args);
      this.args = args;
import io.grpc.LoadBalancer.PickResult;
    public void appendTimeoutInsight(InsightBuilder insight) {
   */
      };
      if (!hasPendingStreams()) {
  /** Immutable state needed for picking. 'lock' must be held for writing. */
    reportTransportNotInUse = new Runnable() {
        pendingStreams.remove(stream);
    shutdown(status);
            if (pickResult.getAuthorityOverride() != null) {
  public final boolean hasPendingStreams() {
      syncContext.execute(savedReportTransportTerminated);
      for (ClientStreamTracer tracer : tracers) {
    reportTransportTerminated = new Runnable() {
  private Runnable reportTransportTerminated;
import com.google.common.util.concurrent.SettableFuture;



  public ListenableFuture<SocketStats> getStats() {
          }
          listener.transportInUse(true);
      PickResult pickResult = picker.pickSubchannel(stream.args);
      final ClientTransport transport = GrpcUtil.getTransportFromPickResult(pickResult,
        if (runnable != null) {
      CallOptions callOptions = stream.args.getCallOptions();
   *
  }
  private Collection<PendingStream> pendingStreams = new LinkedHashSet<>();
      PickerState state = pickerState;
    this.defaultAppExecutor = defaultAppExecutor;
 * See the License for the specific language governing permissions and
    for (final PendingStream stream : toProcess) {
      syncContext.executeLater(new Runnable() {

   * Caller must call {@code syncContext.drain()} outside of lock because this method may
 */
  final int getPendingStreamsCount() {

import io.grpc.Status;
    }

        }
      if (callOptions.isWaitForReady() && pickResult.hasResult()) {
 *
            tracers);
  public InternalLogId getLogId() {
      pendingStream.lastPickStatus = pickResult.getStatus();
    }
          }
import io.grpc.MethodDescriptor;
    ArrayList<PendingStream> toRemove = new ArrayList<>();
import io.grpc.ClientStreamTracer;
    synchronized (lock) {
      if (!hasPendingStreams()) {

      synchronized (lock) {
        syncContext.executeLater(reportTransportTerminated);
  public final void shutdown(final Status status) {
  /**

  }
     * terminated.
import java.util.ArrayList;
                args.getMethodDescriptor(), args.getHeaders(), callOptions,
      if (pendingStreams.isEmpty()) {
 * for that stream, at which point the ownership of the stream is transferred to the real transport,
    }
  }
      pickerState = pickerState.withShutdownStatus(status);
  private Runnable reportTransportNotInUse;
    private final Context context = Context.current();
      syncContext.drain();
    Runnable savedReportTransportTerminated;
        return;
      return new PickerState(newPicker, this.shutdownStatus);
  }
    this.listener = listener;
    }
    throw new UnsupportedOperationException("This method is not expected to be called");
  private final InternalLogId logId =
      InternalLogId.allocate(DelayedClientTransport.class, /*details=*/ null);
      }
      // element in pendingStreams.
        }
      }
    /** Runnable may be null. */
   */
    synchronized (lock) {
                tracers);
 * distributed under the License is distributed on an "AS IS" BASIS,
   *        {@link CallOptions}.
    public PickerState withPicker(SubchannelPicker newPicker) {
 * A client transport that queues requests before a real transport is available. When {@link
      }  // else: stay pending
    if (args.getCallOptions().isWaitForReady() && pickResult != null && pickResult.hasResult()) {
   * @param defaultAppExecutor pending streams will create real streams and run buffered operations
            if (pickerState.shutdownStatus != null) {
        if (reportTransportTerminated != null) {
      }
            callOptions = callOptions.withAuthority(pickResult.getAuthorityOverride());
          boolean justRemovedAnElement = pendingStreams.remove(this);
 * You may obtain a copy of the License at
    @Override
 *
      }
        }
  private class PendingStream extends DelayedStream {
      ClientStreamTracer[] tracers) {
      }
import io.grpc.internal.ClientStreamListener.RpcProgress;
          if (!hasPendingStreams() && justRemovedAnElement) {
            args.getMethodDescriptor(), args.getHeaders(), args.getCallOptions(),
    ArrayList<PendingStream> toProcess;
          return new FailingClientStream(state.shutdownStatus, tracers);
    private Runnable createRealStream(ClientTransport transport, String authorityOverride) {
  public final ClientStream newStream(

        // than IDLE_MODE_DEFAULT_TIMEOUT_MILLIS (1 second).
  @Override

 * Unless required by applicable law or agreed to in writing, software
        if (runnable != null) {
import javax.annotation.Nullable;
    }
        reportTransportTerminated = null;
    Collection<PendingStream> savedPendingStreams;
    } finally {
    syncContext.drain();
    reportTransportInUse = new Runnable() {
    this.syncContext = syncContext;
   * Prevents creating any new streams. Buffered streams are not failed and may still proceed
  /**
        }
      savedPendingStreams = pendingStreams;
import java.util.LinkedHashSet;
    // If savedReportTransportTerminated == null, transportTerminated() has already been called in
  private Listener listener;
  @GuardedBy("lock")
  private final Executor defaultAppExecutor;
      savedReportTransportTerminated = reportTransportTerminated;
    }
        realStream = transport.newStream(
import io.grpc.LoadBalancer.PickSubchannelArgs;

      }

            // overwritten by ClientCallImpl if the application sets an authority override
      }
          callOptions = args.getCallOptions();

  public final void ping(final PingCallback callback, Executor executor) {
            }
            syncContext.executeLater(reportTransportNotInUse);
      }
      //   - shutdown() may be called, which may turn pendingStreams into null.
      // hashmap.
          listener.transportInUse(false);
    }
      if (pickerState.shutdownStatus != null) {
    }
      PickSubchannelArgs args = new PickSubchannelArgsImpl(
    }
        // there are pending requests, they will be serialized too, which may be expensive. Since
  static final class PickerState {
  @VisibleForTesting
   * Use the picker to try picking a transport for every pending stream, proceed the stream if the
        tracer.streamClosed(reason);
 * Copyright 2015 The gRPC Authors
  }
      return !pendingStreams.isEmpty();
      toProcess = new ArrayList<>(pendingStreams);
          callOptions.isWaitForReady());
        @Override
        syncContext.executeLater(reportTransportNotInUse);
        @Override
  @Nonnull
      }
 * <p>This transport owns every stream that it has created until a real transport has been picked
      // Between this synchronized and the previous one:
        public void run() {
    pendingStreams.add(pendingStream);
        // race with reprocess()), we will buffer the RPC.  Otherwise, will try with the new picker.
    return ret;
  private final SynchronizationContext syncContext;
        if (pickerState.shutdownStatus != null && reportTransportTerminated != null) {
        if (state.shutdownStatus != null) {
  @Override
      return setStream(realStream);
          syncContext.executeLater(reportTransportTerminated);
import io.grpc.LoadBalancer.SubchannelPicker;
      this.shutdownStatus = shutdownStatus;

import com.google.common.util.concurrent.ListenableFuture;
  /**
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
    private PickerState(SubchannelPicker lastPicker, Status shutdownStatus) {


    SettableFuture<SocketStats> ret = SettableFuture.create();
            // User code provided authority takes precedence over the LB provided one; this will be
        toRemove.add(stream);
              syncContext.executeLater(reportTransportTerminated);
 *     http://www.apache.org/licenses/LICENSE-2.0
   *
 */
    }
          }
    }
    return logId;
        // we are now on transport thread, we need to offload the work to an executor.
    }

        }
    }
        insight.append("wait_for_ready");
   * streams will be served by the latest picker (if a same picker is given more than once, they are
      // Avoid pendingStreams.removeAll() as it can degrade to calling toRemove.contains() for each
   *        in an application executor, which will be this executor, unless there is on provided in
            new FailingClientStream(status, RpcProgress.REFUSED, stream.tracers));
          }
      this.lastPicker = lastPicker;
      while (true) {
              stream.setAuthority(pickResult.getAuthorityOverride());
  private Runnable reportTransportInUse;
    synchronized (lock) {
          if (callOptions.getAuthority() == null
          // away. This is essentially the same behavior as DelayedStream.cancel() but can be done
    /**
        Executor executor = defaultAppExecutor;
import java.util.Collection;
import java.util.concurrent.Executor;
        pendingStreams = new LinkedHashSet<>();
   * <p>This method <strong>must not</strong> be called concurrently with itself.
     * The last picker that {@link #reprocess} has used. May be set to null when the channel has
      if (!hasPendingStreams() && reportTransportTerminated != null) {
import io.grpc.Context;
            listener.transportShutdown(status, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
              && pickResult.getAuthorityOverride() != null) {
          // Drain in-line instead of using an executor as failing stream just throws everything
import java.util.Collections;
        // in-use state may be false. However, it shouldn't cause spurious switching to idleness
          if (state == newerState) {
  }
          runnable.run();
          if (transport != null) {
      super.cancel(reason);
   * <p>This method may be called concurrently with {@code newStream()}, and it's safe.  All pending
   */

  // lazily allocated, since it is infrequently used.
    final Status shutdownStatus;
        Runnable runnable = stream.createRealStream(transport, pickResult.getAuthorityOverride());
    synchronized (lock) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        PickResult pickResult = null;
  DelayedClientTransport(Executor defaultAppExecutor, SynchronizationContext syncContext) {
    ret.set(null);
      this.tracers = tracers;
   * returned; if the transport is shutdown, then a {@link FailingClientStream} is returned.
        // createRealStream may be expensive. It will start real streams on the transport. If
  }
 * #reprocess} is called, this class applies the provided {@link SubchannelPicker} to pick a
      for (PendingStream stream : savedPendingStreams) {
/**
