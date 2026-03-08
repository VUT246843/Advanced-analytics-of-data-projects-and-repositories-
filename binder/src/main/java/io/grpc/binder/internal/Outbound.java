  protected final boolean messageAvailable() {
import io.grpc.Deadline;
        break;
        break;
        int callId,
    SUFFIX_SENT,
  @GuardedBy("this")
    }
    @Nullable
    @Override

  // ======================================
        addMessage(pendingSingleMessage);
      default:

    this.suffixReady = true;
  // Helper methods.
 * you may not use this file except in compliance with the License.
    this.statsTraceContext = statsTraceContext;

    @GuardedBy("this")
  @GuardedBy("this")
    while (canSend()) {

        BinderTransport transport,
    void sendHeaders(Metadata headers) throws StatusException {
            onOutboundState(State.ALL_MESSAGES_SENT);
  @GuardedBy("this")
    }
  private final int writeMessageData(Parcel parcel, InputStream stream) throws IOException {

      }
        + "]";
 *
    } else {

  private boolean suffixReady;
        + "[S="

        } else {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
    if (numDeliveredMessages == 0) {
    @GuardedBy("this")
        onOutboundState(State.CLOSED);
  // ======================================
  @GuardedBy("this")
          parcel.writeInt(size);
  /** Indicates we're ready to send the prefix. */
    private final Metadata headers;

    CLOSED,
    @Nullable
    send();
  private final BinderTransport transport;
          onOutboundState(State.SUFFIX_SENT);
 * distributed under the License is distributed on an "AS IS" BASIS,
      onSuffixReady();
  protected abstract int writePrefix(Parcel parcel) throws IOException, StatusException;
          }
    }
    }

            flags |= TransactionUtils.FLAG_MESSAGE_DATA_IS_PARTIAL;
 * for single-message calls (the most common).
  @Nullable private InputStream firstMessage;
  protected abstract int writeSuffix(Parcel parcel) throws IOException, StatusException;
    }
      case ALL_MESSAGES_SENT:
        if (!messageAvailable() && !suffixReady) {
   * Represents the state of data we've sent in binder transactions.
  }
 * <p>To reduce the cost of locking, BinderStream endeavors to make only a single call to this class
      stream.close();
   */
  protected final void unregister() {
      parcel.get().writeInt(0); // Placeholder for flags. Will be filled in below.
      if (index > 0) {
  @Nullable
  /*
      return 0;
    }
        @Nullable Metadata pendingHeaders,
   * Write prefix data to the given {@link Parcel}.
   */
      onSuffixReady();
        checkState(current == State.INITIAL);

          flags |= writePrefix(parcel.get());
  private final InputStream peekNextMessage() {
import io.grpc.Status;
import com.google.errorprone.annotations.concurrent.GuardedBy;
    if (!dataRemaining) {
    @Override
      }
      if (pendingSingleMessage != null) {
    @GuardedBy("this")
  @GuardedBy("this")
      }
      return !messageQueue.isEmpty();
          InputStream messageStream = peekNextMessage();
 * Copyright 2020 The gRPC Authors
  }
      }
  // ----------------------------------
      return false;
 * However, since calls from gRPC are serialized already, the only reason we need to care about
  @GuardedBy("this")
      }
  final StatsTraceContext getStatsTraceContext() {
    }
   */
      // TODO: This is an ugly place for this side-effect.
    // Must not be called after onPrefixReady() (explicitly or via another method that implies it).
      return firstMessage;
    return statsTraceContext;
      this.trailers = trailers;
          return false;
 *
    private final MethodDescriptor<?, ?> method;
  private final int callId;
      messageQueue.add(message);
    }
      messageSize = ((ParcelableInputStream) stream).writeToParcel(parcel);
    } else if (firstMessage == null) {
        // Ensure we don't send anything else and rethrow.
      if (pendingHeaders != null) {
          return false;
      firstMessage = message;
  private void onOutboundState(State outboundState) {

  @Nullable private Queue<InputStream> messageQueue;
        default:
  /**
      onPrefixReady();
    @GuardedBy("this")
      case PREFIX_SENT:
 * limitations under the License.
        + numDeliveredMessages
  private Outbound(BinderTransport transport, int callId, StatsTraceContext statsTraceContext) {
      super(transport, callId, statsTraceContext);
  // Internals.
import static com.google.common.base.Preconditions.checkState;
      MetadataHelper.writeMetadata(parcel, trailers);
  }
 * threading is the onTransportReady() call (when flow-control unblocks us).
    return transport.isReady();
        BlockPool.releaseBlock(block);
      } catch (StatusException se) {
          if (!messageAvailable() && !suffixReady) {
      return messageQueue.peek();
    try (ParcelHolder parcel = ParcelHolder.obtain()) {
    checkTransition(this.outboundState, outboundState);
  static final class ServerOutbound extends Outbound {

  final boolean isReady() {
  }

    @Override
        case ALL_MESSAGES_SENT:
  final void addMessage(InputStream message) throws StatusException {
 *
    private Status closeStatus;
      send();
  private final StatsTraceContext statsTraceContext;

import java.util.concurrent.ConcurrentLinkedQueue;
            break;
  @GuardedBy("this")
      headers.discardAll(TIMEOUT_KEY);
    ServerOutbound(BinderTransport transport, int callId, StatsTraceContext statsTraceContext) {
          break;
        if (!prefixReady) {
 * <p>A note on threading: All calls into this class are expected to hold this object as a lock.

    @GuardedBy("this")
  // ----------------------------------
  }
  }
      }
 * Licensed under the Apache License, Version 2.0 (the "License");

  private int numDeliveredMessages;
      onSuffixReady();
            break;
package io.grpc.binder.internal;
  // =====================
      } finally {
        if (size <= 0) {
        this.headers = pendingHeaders;
      int dataSize = parcel.get().dataSize();


        break;
 * <p><b>IMPORTANT:</b> To avoid potential deadlocks, this class may only call unsynchronized
  }
    protected int writeSuffix(Parcel parcel) throws IOException {
      int flags = TransactionUtils.writeStatus(parcel, closeStatus);
  /**
    return getClass().getSimpleName()
    }
  // ======================================
 * methods of the BinderTransport class.
          } else {
      this.closeStatus = closeStatus;
      switch (outboundState) {

    onPrefixReady(); // This is implied.
 */

  protected final void sendInternal() throws StatusException {
      case PREFIX_SENT:
    PREFIX_SENT,
   * @return any additional flags to be set on the transaction.
   */
      case SUFFIX_SENT:
   *
    }
        StatsTraceContext statsTraceContext) {
      // Client doesn't include anything in the suffix.


        // Note that if we have the suffix but no messages in this state, it means we've been closed
        checkNotNull(messageQueue).poll();

        addMessage(singleMessage);
      this.trailers = trailers;
 *
          // Fall-through.
    @GuardedBy("this")
        case PREFIX_SENT:

            checkState(suffixReady);
  private final boolean canSend() {
 * <p>Also handles reporting to the {@link StatsTraceContext}.
import io.grpc.MethodDescriptor;
  private static void checkTransition(State current, State next) {
      if (this.closeStatus != null) {
    protected int writePrefix(Parcel parcel) throws IOException, StatusException {
          }
  final void onTransportReady() throws StatusException {
  }
 * Sends the set of outbound transactions for a single BinderStream (rpc).
      this.statsTraceContext = statsTraceContext;
        + "/NDM="
 * Unless required by applicable law or agreed to in writing, software
   * @param parcel the transaction parcel to write to.
      MetadataHelper.writeMetadata(parcel, headers);

    }
    void setDeadline(Deadline deadline) {
 *
      onSuffixReady();
        }
      int index = numDeliveredMessages++;
  protected final void onSuffixReady() {
      transport.sendTransaction(callId, parcel);
        break;

      send();
    @Nullable

          parcel.writeByteArray(block, 0, size);
        Status closeStatus,
  /**
    private Metadata trailers;
  private boolean prefixReady;

      parcel.get().writeInt(transactionIndex++);
import static com.google.common.base.Preconditions.checkNotNull;
   * messages.
    @GuardedBy("this")
import android.os.Parcel;
      messageSize = 0;
      TransactionUtils.fillInFlags(parcel.get(), flags);
    } else if (messageQueue != null) {
  // For reporting to StatsTraceContext.
      messageQueue = new ConcurrentLinkedQueue<>();
        // early.
  }
      byte[] block = BlockPool.acquireBlock();
        MethodDescriptor<?, ?> method,
 * <p>Handles buffering internally for flow control, and splitting large messages into multiple
   */
    }
import io.grpc.Metadata;
      unregister();
      headers.put(TIMEOUT_KEY, deadline.timeRemaining(TimeUnit.NANOSECONDS));
      }
    protected int writeSuffix(Parcel parcel) throws IOException, StatusException {
  @GuardedBy("this")
  /** Call to add a message to be delivered. Implies onPrefixReady(). */
      this.headers = headers;
      this.method = method;
          messageSize += size;
   * trailers).
  protected final void onPrefixReady() {
    if (messageQueue != null) {
    if (messageQueue != null) {
    this.prefixReady = true;
          return false;
abstract class Outbound {
        throw new AssertionError();
      parcel.writeString(method.getFullMethodName());
    }
import io.grpc.internal.StatsTraceContext;
/**
    int flags = 0;
          // Fall-through.
  // ===================
   *
  @SuppressWarnings("fallthrough")
    INITIAL,
      case CLOSED: // hah.
  @GuardedBy("this")
  @GuardedBy("this")
      return 0;
      if (this.closeStatus != null) {

          }
    private Metadata headers;
        + outboundState
  }
      return 0;
    if (stream instanceof ParcelableInputStream) {
   * Indicates we have everything ready to send the suffix. This implies we have all outgoing
            dataRemaining = true;
        if (!suffixReady) {
   * @param parcel the transaction parcel to write to.
  }
  // Server-side outbound transactions.
  @GuardedBy("this")
        }
 * See the License for the specific language governing permissions and
  }
      send();
    @GuardedBy("this")
      this.headers = headers;
    }
      checkState(this.trailers == null);
      super(transport, callId, statsTraceContext);
      return numDeliveredMessages == 0;
 *
          } else {
    @GuardedBy("this")
        break;
    @GuardedBy("this")
    }
      throw Status.INTERNAL.withCause(e).asException();
          }
      onPrefixReady();
    switch (next) {

  }
        return TransactionUtils.FLAG_EXPECT_SINGLE_MESSAGE;
          if (messageStream != null) {
import static io.grpc.internal.GrpcUtil.TIMEOUT_KEY;
   * messages, and any additional data which needs to be send after the last message. (e.g.
  private int transactionIndex;
    } else {
    }

    switch (outboundState) {
            // There's still more message data to deliver, break out.
          throw new AssertionError();

      flags |= TransactionUtils.FLAG_MESSAGE_DATA_IS_PARCELABLE;
    @GuardedBy("this")
            flags |= TransactionUtils.FLAG_MESSAGE_DATA;
      try {
      try {

    return flags;
        return;
        checkState(current == State.ALL_MESSAGES_SENT);
import io.grpc.StatusException;

      }
      int flags = 0;

    // The transport has become ready, attempt sending.

      send();
  static final class ClientOutbound extends Outbound {

        return;
    }
    return null;
        }
          if (suffixReady && !messageAvailable()) {
   * Write suffix data to the given {@link Parcel}.
        checkState(current == State.PREFIX_SENT);
  private int messageSize;
 */
  @GuardedBy("this")
      case ALL_MESSAGES_SENT:
      }

  private State outboundState = State.INITIAL; // Represents what we've delivered.
        throw se;
        throws StatusException {
    this.transport = transport;
    ALL_MESSAGES_SENT,
    // Implies onPrefixReady() and onSuffixReady().
  // For reporting to StatsTraceContext.
      statsTraceContext.clientOutboundHeaders();
 *
      if (method.getType().serverSendsOneMessage()) {
  public synchronized String toString() {
    this.outboundState = outboundState;

  @GuardedBy("this")
      messageQueue.add(message);
        // We can only send something if we have messages or the suffix.
  }
        sendInternal();
    this.callId = callId;
          flags |= TransactionUtils.FLAG_SUFFIX;
  }
    }
      statsTraceContext.outboundWireSize(dataSize);
      return flags;
  /**
          onOutboundState(State.PREFIX_SENT);
      }
      statsTraceContext.outboundMessage(index);
    private final StatsTraceContext statsTraceContext;
        int size = stream.read(block);

    @GuardedBy("this")
      default:
    }
    @GuardedBy("this")
      statsTraceContext.outboundMessageSent(index, messageSize, messageSize);
        }

    return isReady();
import java.util.Queue;
 * You may obtain a copy of the License at

    }
    }
/*
      this.closeStatus = closeStatus;
import java.util.concurrent.TimeUnit;
        return false;

   * @return any additional flags to be set on the transaction.
   * The index of the next transaction we'll send, allowing the receiver to re-assemble out-of-order

  // Client-side outbound transactions.
      if (singleMessage != null) {
  enum State {
  final void send() throws StatusException {
  }
  @GuardedBy("this")
  }
          parcel.writeInt(0);
          flags |= TransactionUtils.FLAG_PREFIX;
    transport.unregisterCall(callId);
import java.io.IOException;
        Metadata trailers)
import javax.annotation.Nullable;
    } catch (IOException e) {
      case INITIAL:
  }
        break;
 *
}
        @Nullable InputStream pendingSingleMessage,

    void sendHalfClose() throws StatusException {
    } else {
    void sendClose(Status closeStatus, Metadata trailers) throws StatusException {
        Metadata headers,
    void sendSingleMessageAndHalfClose(@Nullable InputStream singleMessage) throws StatusException {

      send();
      checkState(this.trailers == null);

  }
          if (size == block.length) {
        break;
    void sendSingleMessageAndClose(
  }
      onPrefixReady();
        case INITIAL:
          flags |= writeSuffix(parcel.get());
 *     http://www.apache.org/licenses/LICENSE-2.0

import java.io.InputStream;
    } else if (firstMessage != null) {
  // Updates to delivery.
      statsTraceContext.outboundUncompressedSize(dataSize);
    @Override
    ClientOutbound(
    boolean dataRemaining = false;
            flags |= writeMessageData(parcel.get(), messageStream);
  @GuardedBy("this")
      MetadataHelper.writeMetadata(parcel, headers);
 * transactions where necessary.

    protected int writePrefix(Parcel parcel) throws IOException, StatusException {
