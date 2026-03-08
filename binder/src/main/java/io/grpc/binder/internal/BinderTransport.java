      }
              Verify.verify(existing == null, "impossible appearance of %s", existing);
      this.shutdownStatus = shutdownStatus;
  /** The number of in-flight bytes we should receive between sendings acks to our peer. */
      ongoingCalls.clear();
      parcel.get().writeInt(0); // Placeholder for flags. Will be filled in below.
  private boolean handleTransactionInternal(int code, Parcel parcel) {
    unregisterCall(inbound.callId);

    // Otherwise, this exception from transact is unexpected.

      int size = parcel.dataSize();
import io.grpc.Internal;
  private static final Logger logger = Logger.getLogger(BinderTransport.class.getName());
  @VisibleForTesting
    if (transportState == TransportState.READY) {
        }
                || current == TransportState.SETUP

            }
  protected Inbound<?> createInbound(int callId) {
  @GuardedBy("this")
  }
      Inbound<?> inbound = ongoingCalls.get(code);
  }
  private final ScheduledExecutorService scheduledExecutorService;
    return scheduledExecutorService;
    return logId;
  }
      throw Status.FAILED_PRECONDITION.withDescription("Transport not ready.").asException();
    // Send a transaction to acknowledge reception of incoming data.
      case READY:
    } else {
      }
                Status.UNAVAILABLE.withDescription("transport shutdown by peer"), true);
  }
  synchronized LeakSafeOneWayBinder getIncomingBinderForTesting() {
  @GuardedBy("this")
      return Status.UNAVAILABLE.withCause(e);
      iBinder.transact(SETUP_TRANSPORT, parcel);
}
    }


  }
      } catch (NoSuchElementException e) {
  // Override in child class.
    return !flowController.isTransmitWindowFull();
          case PING_RESPONSE:
   * Version code for this wire format.
 * exposed to individual stream instances need to use atomic or volatile types, since those calls
import static com.google.common.base.Preconditions.checkNotNull;
    // may continue).

  /**
    ownedFutures.add(future);
          Level.FINE,


  @Internal
import java.util.concurrent.ConcurrentHashMap;
  protected Attributes attributes;
  /**
  static final int ACKNOWLEDGE_BYTES = IBinder.FIRST_CALL_TRANSACTION + 2;
import android.os.DeadObjectException;
  /**
import javax.annotation.Nullable;
      try (ParcelHolder parcel = ParcelHolder.obtain()) {
import com.google.common.util.concurrent.ListenableFuture;
  }
            /* data= */ null, // TODO: Keep track of these stats with TransportTracer or similar.
  abstract void notifyShutdown(Status shutdownStatus);
  private final void sendShutdownTransaction() {
  }
  /**
        break;
  protected final OneWayBinderProxy.Decorator binderDecorator;
      throw shutdownStatus.asException();
import io.grpc.InternalChannelz.SocketStats;
    flowController = new FlowController(TRANSACTION_BYTES_WINDOW);
      setState(TransportState.SHUTDOWN);
  }
            }
import io.grpc.Status;
  static final int FIRST_CALL_ID = IBinder.FIRST_CALL_TRANSACTION + RESERVED_TRANSACTIONS;
import io.grpc.Attributes;

 * Base class for binder-based gRPC transport.
  @GuardedBy("this")
  }
  // Only read/written on @BinderThread.
    try {

  }
        Inbound<?> inbound = ongoingCalls.get(i.next());
    if (inState(TransportState.SHUTDOWN_TERMINATED)) {
  @VisibleForTesting


   */
    checkTransition(transportState, newState);
  private static final int RESERVED_TRANSACTIONS = 1000;

              if (inState(TransportState.SHUTDOWN)) {
                || current == TransportState.READY);
  /** A transport attribute to hold the {@link InboundParcelablePolicy}. */
  @BinderThread

import static com.google.common.base.Preconditions.checkState;
  public static final Attributes.Key<InboundParcelablePolicy> INBOUND_PARCELABLE_POLICY =
        if (inbound != null) { // Calls can be removed out from under us.
    } catch (RemoteException re) {
    ongoingCalls = new ConcurrentHashMap<>();
  @GuardedBy("this")
  protected boolean setOutgoingBinder(OneWayBinderProxy binder) {
import java.util.Iterator;
        new InternalChannelz.SocketStats(
            // TODO: SocketOptions are meaningless for binder but we're still forced to provide one.
      int flags = TransactionUtils.writeStatus(parcel.get(), status);
      Attributes.Key.create("internal:server-authority");
    return this.incomingBinder;
    scheduledExecutorService = executorServicePool.getObject();
    // receive any data.
          sendAcknowledgeBytes(checkNotNull(outgoingBinder), numIncomingBytes);
  // Registers the specified future for eventual safe cancellation upon shutdown/terminate.
  /** Send to acknowledge receipt of rpc bytes, for flow control. */
    if (code < FIRST_CALL_ID) {
            break;
    int dataSize = parcel.get().dataSize();
  // Override in child class.
  final void sendOutOfBandClose(int callId, Status status) {
  /** A ping request. */

    } catch (RemoteException re) {
          case SHUTDOWN_TRANSPORT:
        Status.UNAVAILABLE.withDescription(
   *
  final void sendSetupTransaction(OneWayBinderProxy iBinder) {

        synchronized (this) {
@ThreadSafe
          case ACKNOWLEDGE_BYTES:
  @GuardedBy("this")
    if (e instanceof DeadObjectException || e instanceof TransactionTooLargeException) {
 *
              }
      return true;
    }
            synchronized (this) {
 * See the License for the specific language governing permissions and
        true);
    } catch (RemoteException re) {
    sendSetupTransaction(checkNotNull(outgoingBinder));
  }
  }
            break;
  private void sendAcknowledgeBytes(OneWayBinderProxy iBinder, long n) {
      Attributes.Key.create("internal:remote-uid");
  final void setState(TransportState newState) {
   * Sets the binder to use for sending subsequent transactions to our peer.
 */
import io.grpc.binder.internal.LeakSafeOneWayBinder.TransactionHandler;
  @Override
                inbound.closeAbnormal(shutdownStatus);
 * Unless required by applicable law or agreed to in writing, software

  @GuardedBy("this")
      try {
        throw statusFromRemoteException(re).asException();
  @GuardedBy("this")
        break;
  protected BinderTransport(

  @GuardedBy("this")
  public static final Attributes.Key<Integer> REMOTE_UID =
      scheduledExecutorService.execute(

      logger.log(Level.FINER, "Failed sending oob close transaction", e);
    if (outgoingBinder != null) {
   * that's not possible, {@link EARLIEST_SUPPORTED_WIRE_FORMAT_VERSION} should be updated below.
import android.os.Parcel;
            break;
      while (isReady() && i.hasNext()) {
            if (inbound != null) {
  private static final int TRANSACTION_BYTES_WINDOW_FORCE_ACK = 16 * 1024;
   * responsible for handling this.
  boolean isShutdown() {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * https://github.com/grpc/proposal/blob/master/L73-java-binderchannel/wireformat.md
   * the binder. and from the host s Followed by: int wire_protocol_version IBinder
            releaseExecutors();

   */
    if (flowController.handleAcknowledgedBytes(numBytes)) {
    try {
    executorServicePool.returnObject(scheduledExecutorService);
        outgoingBinder.transact(PING, parcel);
    return attributes;
   */
  private static void checkTransition(TransportState current, TransportState next) {
  public final synchronized Attributes getAttributes() {
  private static final int PING_RESPONSE = IBinder.FIRST_CALL_TRANSACTION + 4;
      return true;

                // No more ongoing calls, and we're shutdown. Finish the shutdown.
      InternalLogId logId) {
   *
      }
  public final ListenableFuture<SocketStats> getStats() {
    incomingBinder = new LeakSafeOneWayBinder(this::handleTransaction);
  /** The number of incoming bytes we've received. */
    }
  @GuardedBy("this")
  public final ScheduledExecutorService getScheduledExecutorService() {
import static com.google.common.util.concurrent.Futures.immediateFuture;
 * multiple locks in two different orders can happen easily. E.g. binder transactions will arrive in
  private long acknowledgedIncomingBytes;

      } catch (RemoteException re) {
  /** Reserved transaction IDs for any special events we might need. */
    try (ParcelHolder parcel = ParcelHolder.obtain()) {
    NOT_STARTED, // We haven't been started yet.
              synchronized (inbound) {
    }
    TransactionHandler currentHandler = incomingBinder.getHandler();
    }
 * this class, and need to passed to a stream instance, whereas gRPC calls on a stream instance will
  }

/**
  }
 * <p>A note on synchronization. The nature of this class's interaction with each stream
    return future;

          default:
  @Internal
  @Nullable

      if (inbound != null) {
 *
      ownedFutures.clear();
        }
  protected void handleSetupTransport(Parcel parcel) {}
  @Internal public static final int WIRE_FORMAT_VERSION = 1;
      notifyShutdown(shutdownStatus);
        checkState(current == TransportState.SHUTDOWN);
 * (bi-directional communication between gRPC calls and binder transactions) means that acquiring
 * Licensed under the Apache License, Version 2.0 (the "License");
  }

   * active transport.
    } catch (RemoteException re) {
      }
    return immediateFuture(
            /* local= */ attributes.get(Grpc.TRANSPORT_ATTR_LOCAL_ADDR),
  }
  /** The first call ID we can use. */
    SHUTDOWN_TERMINATED // We've been shutdown completely (or we failed to start). We can't send or
   * <p>Returns true for success, false if the process hosting 'binder' is already dead. Callers are
 *
import android.os.RemoteException;
  }
      sendShutdownTransaction();

      binder.getDelegate().linkToDeath(this, 0);
              future.cancel(false); // No effect if already isDone().
  @Internal public static final int EARLIEST_SUPPORTED_WIRE_FORMAT_VERSION = 1;
            break;
    }
  /** The states of this transport. */
import android.os.TransactionTooLargeException;
      }
            }
      if (inbound == null) {
    }
  @Internal public static final int SHUTDOWN_TRANSPORT = IBinder.FIRST_CALL_TRANSACTION + 1;
public abstract class BinderTransport implements IBinder.DeathRecipient {
   * Returns whether this transport is able to send rpc transactions. Intentionally unsynchronized
 * <p><b>IMPORTANT</b>: This implementation must comply with this published wire format.
        && (forceTerminate || ongoingCalls.isEmpty())) {

  }
  }
    shutdownInternal(
        i.remove();
      }
  @GuardedBy("this")
      logger.log(
    }
        inbound.handleTransaction(parcel);
  }
                shutdownInternal(shutdownStatus, true);
  }
    SHUTDOWN, // We've been shutdown and won't accept any additional calls (thought existing calls
              // Not holding any locks here just in case some listener runs on a direct Executor.

  @GuardedBy("this")
              notifyTerminated();
  final void sendSetupTransaction() {
  }
  @GuardedBy("this")
import com.google.common.base.Verify;
        // a fresh transport instance on both sides.
            synchronized (this) {
import java.util.LinkedHashSet;
  final void sendTransaction(int callId, ParcelHolder parcel) throws StatusException {

  @GuardedBy("this")
      case SHUTDOWN_TERMINATED:
 *
  private final FlowController flowController;
      OneWayBinderProxy.Decorator binderDecorator,
import java.util.ArrayList;
  }
      default:
   * Attribute used to store the Android UID of the remote app. This is guaranteed to be set on any
  @GuardedBy("this")

          }
      scheduledExecutorService.execute(
      } catch (RemoteException re) {
    } else {
    int id = requestParcel.readInt();
import java.util.Map;
            }
  private TransportState transportState = TransportState.NOT_STARTED;

 * ready).
            inbound = createInbound(code);
  public static final Attributes.Key<String> SERVER_AUTHORITY =
  private static final int TRANSACTION_BYTES_WINDOW = 128 * 1024;
    if (!isShutdown()) {
    this.outgoingBinder = binder;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      }
import io.grpc.binder.InboundParcelablePolicy;
  @GuardedBy("this")
      }
            /* security= */ null));
          inbound.onTransportReady();

  /** The number of incoming bytes we've told our peer we've received. */
  /** The authority of the server. */
        switch (code) {
      outgoingBinder.transact(callId, parcel);
  static final int LAST_CALL_ID = IBinder.LAST_CALL_TRANSACTION;

    if (currentHandler != null) {
            "Peer process crashed, exited or was killed (binderDied)"),


      } catch (RemoteException re) {
      }

  }
        return false;
      return false;
    SETUP, // We're setting up the connection.
      ObjectPool<ScheduledExecutorService> executorServicePool,
import java.util.concurrent.ScheduledExecutorService;
import io.grpc.InternalLogId;
      case SETUP:

    this.binderDecorator = binderDecorator;

    } catch (StatusException e) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final LinkedHashSet<Integer> callIdsToNotifyWhenReady = new LinkedHashSet<>();
          Level.SEVERE, "Terminating transport for uncaught Exception in transaction " + code, e);
  /** A response to a ping. */
      parcel.get().writeLong(n);
  /** The last call ID we can use. */

    }
  /**
  boolean inState(TransportState transportState) {
import java.util.logging.Logger;
  protected Status shutdownStatus;
import io.grpc.Grpc;
 * <p>The split between Outbound &amp; Inbound helps reduce this risk, but not entirely remove it.
              // Can't happen as only one invocation of handleTransaction() is running at a time.
  protected final ConcurrentHashMap<Integer, Inbound<?>> ongoingCalls;
      if ((numIncomingBytes - acknowledgedIncomingBytes) > TRANSACTION_BYTES_WINDOW_FORCE_ACK) {

              }
import java.util.List;
            handleSetupTransport(parcel);
    try (ParcelHolder parcel = ParcelHolder.obtain()) {
    try (ParcelHolder parcel = ParcelHolder.obtain()) {
  Map<Integer, Inbound<?>> getOngoingCalls() {
    } else if (outgoingBinder == null) {
        acknowledgedIncomingBytes = numIncomingBytes;
        break;
          case PING:
      logger.log(
  private static final int PING = IBinder.FIRST_CALL_TRANSACTION + 3;
        return true;
    this.executorServicePool = executorServicePool;
  @GuardedBy("this")
        outgoingBinder.transact(SHUTDOWN_TRANSPORT, parcel);
    boolean removed = (ongoingCalls.remove(callId) != null);
  private long numIncomingBytes;
import io.grpc.internal.ObjectPool;
  @Internal public static final int SETUP_TRANSPORT = IBinder.FIRST_CALL_TRANSACTION;
    transportState = newState;
  }
    }
              Inbound<?> existing = ongoingCalls.put(code, inbound);
      sendTransaction(callId, parcel);
  }

        // This unhandled exception may have put us in an inconsistent state. Force terminate the
  }
import java.util.logging.Level;
    if (flowController.notifyBytesSent(dataSize)) {
 * Copyright 2020 The gRPC Authors
        checkState(
 * <p>For this reason, while most state within this class is guarded by this instance, methods
    }
          if (!isShutdown()) {
   */
  /** The max number of "in-flight" bytes before we start buffering transactions. */
    READY, // The transport is ready.
  @Nullable private OneWayBinderProxy outgoingBinder;
  protected enum TransportState {
        shutdownInternal(Status.INTERNAL.withCause(e), true);
  final void shutdownInternal(Status shutdownStatus, boolean forceTerminate) {

    }
  /** The version code of the earliest wire format we support. */
  protected void restrictIncomingBinderToCallsFrom(int allowedCallingUid) {
/*
   */
            shutdownInternal(
      Attributes.Key.create("internal:inbound-parcelable-policy");
      TransactionUtils.fillInFlags(parcel.get(), flags | TransactionUtils.FLAG_OUT_OF_BAND_CLOSE);
   * Sent from the client to host service binder to initiate a new transport, and from the host to

    }
      ArrayList<Inbound<?>> calls = new ArrayList<>(ongoingCalls.values());


        synchronized (this) {
        replyParcel.get().writeInt(id);
package io.grpc.binder.internal;
      shutdownInternal(statusFromRemoteException(re), true);
    Attributes attributes = getAttributes();

    if (!inState(TransportState.SHUTDOWN_TERMINATED)
  protected synchronized void sendPing(int id) throws StatusException {
    }
import javax.annotation.concurrent.ThreadSafe;
        // Ignore.
    return Status.INTERNAL.withCause(e);

      setState(TransportState.SHUTDOWN_TERMINATED);
import com.google.common.annotations.VisibleForTesting;
      callIdsToNotifyWhenReady.addAll(ongoingCalls.keySet());
  final boolean isReady() {
        checkState(current == TransportState.NOT_STARTED || current == TransportState.SETUP);


  final boolean handleTransaction(int code, Parcel parcel) {
      // Possibly shutdown (not synchronously, since inbound is held).
        checkState(current == TransportState.NOT_STARTED);
      // The LinkedHashSet contract guarantees that an id already present in this collection will
  @GuardedBy("this")
  @GuardedBy("this")
    }
   * <p>Should this change, we should still endeavor to support earlier wire-format versions. If

    return inState(TransportState.SHUTDOWN) || inState(TransportState.SHUTDOWN_TERMINATED);
      try (ParcelHolder parcel = ParcelHolder.obtain()) {
  private final LeakSafeOneWayBinder incomingBinder;
          () -> {
  final void unregisterCall(int callId) {
    }
    return this.transportState == transportState;
  @GuardedBy("this")
 * You may obtain a copy of the License at
  void releaseExecutors() {
  }
        // Ignore.
import io.grpc.InternalChannelz;
    } catch (RuntimeException e) {

  /** Send to shutdown the transport from either end. */
      synchronized (this) {

  private final void handlePing(Parcel requestParcel) {
  @GuardedBy("this")
 * <p>This is used on both the client and service sides of the transport.
  @GuardedBy("this")
        // Ignore.
      parcel.get().writeInt(WIRE_FORMAT_VERSION);
 * will already be synchronized on the individual RPC objects.

    try {
    return ongoingCalls;
      numIncomingBytes += size;
import io.grpc.StatusException;
  }
 * limitations under the License.
      synchronized (this) {
      logger.log(Level.FINE, "transmit window now full " + this);
  private final ObjectPool<ScheduledExecutorService> executorServicePool;
  abstract void notifyTerminated();
          });
  final void handleAcknowledgedBytes(long numBytes) {
            break;

          });
        outgoingBinder.transact(PING_RESPONSE, replyParcel);
  @VisibleForTesting
   *
  @BinderThread
        outgoingBinder.getDelegate().unlinkToDeath(this, 0);
            }
            handleAcknowledgedBytes(parcel.readLong());
      }
        break;
import com.google.errorprone.annotations.concurrent.GuardedBy;

 *
 *
          case SETUP_TRANSPORT:
          () -> {
   * client_transports_callback_binder
   * <p>Subclasses should call this as early as possible but not from a constructor.
            new InternalChannelz.SocketOptions.Builder().build(),
      iBinder.transact(ACKNOWLEDGE_BYTES, parcel);
            current == TransportState.NOT_STARTED
  // Override in child class.

 *
        parcel.get().writeInt(id);
    this.logId = logId;
            for (Inbound<?> inbound : calls) {

    binder = binderDecorator.decorate(binder);
        parcel.get().writeInt(0);
import java.util.NoSuchElementException;
  @GuardedBy("this")
    }
        }
        throw new AssertionError();
            handlePingResponse(parcel);

        // Send empty flags to avoid a memory leak linked to empty parcels (b/207778694).
import java.util.concurrent.Future;
 * you may not use this file except in compliance with the License.
  }
      incomingBinder.setHandler(newCallerFilteringHandler(allowedCallingUid, currentHandler));

      Attributes attributes,
  @Internal
            for (Future<?> future : futuresToCancel) {

    return null;

  private final List<Future<?>> ownedFutures = new ArrayList<>(); // To cancel upon terminate.
      ArrayList<Future<?>> futuresToCancel = new ArrayList<>(ownedFutures);
    this.attributes = attributes;

  public final InternalLogId getLogId() {
import static io.grpc.binder.internal.TransactionUtils.newCallerFilteringHandler;

      incomingBinder.detach();
import android.os.IBinder;
      parcel.get().writeStrongBinder(incomingBinder);
  }
      shutdownInternal(statusFromRemoteException(re), true);
  }
        // whole transport so our peer knows something is wrong and so that clients can retry with
    }
      case SHUTDOWN:
 * need to call into this class to send a transaction (possibly waiting for the transport to become
      throw statusFromRemoteException(re).asException();
  @GuardedBy("this")

            /* remote= */ attributes.get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR),
 *
  private static Status statusFromRemoteException(RemoteException e) {
    switch (next) {

  @Nullable
            handlePing(parcel);
  protected final <T extends Future<?>> T register(T future) {
  public synchronized void binderDied() {
   * since this will be called while Outbound is held.
  @BinderThread
  // Only read/written on @BinderThread.
import androidx.annotation.BinderThread;
      Iterator<Integer> i = callIdsToNotifyWhenReady.iterator();
  private final InternalLogId logId;


  // Override in child class.
  }
    if (removed && ongoingCalls.isEmpty()) {
      // not lose its priority if we re-insert it here.

      // These are to be expected from time to time and can simply be retried.
          "handleAcknowledgedBytes: Transmit Window No-Longer Full. Unblock calls: " + this);
      try (ParcelHolder replyParcel = ParcelHolder.obtain()) {
        }
  protected void unregisterInbound(Inbound<?> inbound) {
  protected void handlePingResponse(Parcel parcel) {}




      return handleTransactionInternal(code, parcel);
 */

            return false;
  @GuardedBy("this")
  }
