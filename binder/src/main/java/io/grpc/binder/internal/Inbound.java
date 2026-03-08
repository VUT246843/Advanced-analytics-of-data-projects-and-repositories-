  @GuardedBy("this")
        handleSuffix(flags, parcel);
  @GuardedBy("this")

import io.grpc.internal.ServerStream;
import io.grpc.Status;
    return suffixAvailable && firstQueuedTransactionIndex >= suffixTransactionIndex;
    }
  // ======================================
    closeAbnormal(status, status, false);
      return;
      default:
    @Override

import java.util.ArrayList;
    if (queuedTransactionData == null) {
        // That's the last of the messages delivered.
      trailers = MetadataHelper.readMetadata(parcel, attributes);
import javax.annotation.Nullable;
      if (numReceivedMessages == 0 && lastBlockOfMessage && index == firstQueuedTransactionIndex) {
  private void lookForCompleteMessage() {
 * you may not use this file except in compliance with the License.

    InputStream message;
    return false;
  private void enqueueTransactionData(int index, TransactionData data) {
  @GuardedBy("this")
      if (!isOobFromRemote) {
  @GuardedBy("this")
    boolean lastBlockOfMessage = true;
    checkTransition(this.deliveryState, deliveryState);
      onDeliveryState(State.CLOSED);
  public final synchronized InputStream next() {

        } else if (messageAvailable()) {
  @Nullable
            // Found a complete message.
  @GuardedBy("this")



    private Metadata trailers;


            return false;
  private Inbound(BinderTransport transport, Attributes attributes, int callId) {
  private void reportInboundSize(int size) {
import io.grpc.Attributes;
      ServerStream stream;
  }

      this.stream = stream;
  @Nullable
        + (listener != null)
      } catch (StatusException se) {
      return "TransactionData["
            current,
          // Missing block.
    @GuardedBy("this")
  // Internals.
        }
    @GuardedBy("this")
      case PREFIX_DELIVERED:
  // Server-side inbound transactions.
        checkState(current == State.PREFIX_DELIVERED, "%s -> %s", current, next);
    if (!isClosed()) {
      }
      boolean hasPrefix = TransactionUtils.hasFlag(flags, TransactionUtils.FLAG_PREFIX);
      if ((flags & TransactionUtils.FLAG_MESSAGE_DATA_IS_PARTIAL) != 0) {
  protected StatsTraceContext statsTraceContext;
          deliver();
    if (statsTraceContext != null && inboundDataSize != 0) {
    // Report transport readiness to the listener, and the outbound data.
  @GuardedBy("this")
      inboundDataSize = 0;
  private State deliveryState = State.UNINITIALIZED;

    checkNotNull(statsTraceContext);
        suffixTransactionIndex = index;
        handleMessageData(flags, index, parcel);
/**
      closeAbnormal(se.getStatus());
      }


  public void requestMessages(int num) {

    if (delivering) {

    numRequestedMessages += num;
import io.grpc.internal.ClientStreamListener.RpcProgress;
  private final boolean canDeliver() {
  }
          firstQueuedTransactionIndex += 1;
      numBytes = parcel.dataPosition() - startPos;

    delivering = true;

}
        if (suffixAvailable) {
    @GuardedBy("this")
        handlePrefix(flags, parcel);
    }
    }
        if (producingMessages) {
        statsTraceContext.streamClosed(status);
  @Override
      unregister();
    @Override
    ServerInbound(BinderServerTransport transport, Attributes attributes, int callId) {
    }
    final boolean lastBlockOfMessage;
    @GuardedBy("this")
  final void closeAbnormal(Status status) {
      this.numBytes = numBytes;
    protected void handlePrefix(int flags, Parcel parcel) throws StatusException {
  @GuardedBy("this")
  @GuardedBy("this")
      StatsTraceContext statsTraceContext =
  private static void checkTransition(State current, State next) {
    // out-of-order messages, a server-side instance can remain in this state for multiple

   */
  /*
      queuedTransactionData = new ArrayList<>(16);
        lastBlockOfMessage = false;
      case CLOSED:
    }
    numReceivedMessages += 1;
        checkState(current == State.UNINITIALIZED, "%s -> %s", current, next);
  @GuardedBy("this")
  // ===================


    if (offset < queuedTransactionData.size()) {
    nextCompleteMessageEnd = 0;
          numBytes += data.numBytes;
    @Override
  final synchronized void handleTransaction(Parcel parcel) {
  private boolean receivedAllTransactions() {
  }
  @GuardedBy("this")
      } else {
  // Helper methods.
    // immediately), and on the server side, this happens as soon as we receive the prefix
        }
  static final class ClientInbound extends Inbound<ClientStreamListener> {
import java.io.InputStream;
      }
import static com.google.common.base.Preconditions.checkNotNull;
        listener.closed(Status.OK);
  @GuardedBy("this")
  }
    private final boolean countsForInUse;
    protected void handlePrefix(int flags, Parcel parcel) throws StatusException {
    // delivered the response headers, and on the server side this state is effectively the same
      block = BlockPool.acquireBlock(numBytes);
      numBytes = parcel.readInt();
    @Nullable final InputStream stream;

      if (hasSuffix) {
    delivering = false;
  }


      case ALL_MESSAGES_DELIVERED:

    }
          + "b "
  private int inboundDataSize;
    int offset = index - firstQueuedTransactionIndex;
    @Override
    // transactions.

        if (listener != null) {
    @Override
    }
    if (listener != null) {
        TransactionData data = queuedTransactionData.remove(0);
          // The first transaction arrived, but it contained no message data.
  @GuardedBy("this")
  // ======================================
import io.grpc.internal.ClientStreamListener;

      // Single block.
  @GuardedBy("this")
  @GuardedBy("this")
  @Nullable
 * See the License for the specific language governing permissions and
    } else if (offset > queuedTransactionData.size()) {
      super(transport, attributes, callId);
      case ALL_MESSAGES_DELIVERED:
      }
  @Nullable

    @Nullable
      deliverInternal();
          break;
          + (lastBlockOfMessage ? "(last)]" : "]");
  @GuardedBy("this")
        + messageAvailable()
    } else if (numRequestedMessages > 0 && messageAvailable()) {
  }
    enqueueTransactionData(index, new TransactionData(stream, block, numBytes, lastBlockOfMessage));
          }
    } else {
  }
  final void onTransportReady() {
    protected void deliverCloseAbnormal(Status status) {
        synchronized (outbound) {
      queuedTransactionData.set(offset, data);
    @GuardedBy("this")

      listener.closed(closeStatus, RpcProgress.PROCESSED, trailers);

import static com.google.common.base.Preconditions.checkState;
  @GuardedBy("this")
    // The stream is closed.
            // There's a message. We can deliver if we've been asked for messages, and we haven't
        blocks[i] = checkNotNull(data.block);
    UNINITIALIZED,
      listener.halfClosed();
 * distributed under the License is distributed on an "AS IS" BASIS,
  // ------------------------------------
      producingMessages = false;

    this.outbound = outbound;
      numRequestedMessages -= 1;
        throw Status.PERMISSION_DENIED



            nextCompleteMessageEnd = i + 1;
    @Override

    if (numBlocks == 1) {
  private int nextCompleteMessageEnd;
  // =====================
  // Client-side inbound transactions.
 */
  @GuardedBy("this")
  // stats collection.
      boolean wasInitialized = (deliveryState != State.UNINITIALIZED);
      return countsForInUse;
      listener.closed(status, RpcProgress.PROCESSED, new Metadata());

  private InputStream assembleNextMessage() {
        reportInboundMessage(numBytes);


        message = data.stream;
    statsTraceContext.inboundMessage(numReceivedMessages);
 * Copyright 2020 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
        }

    InputStream stream = null;
  }
    SUFFIX_DELIVERED,
      queuedTransactionData.add(data);
        break;
            next);
    }

          listener.messagesAvailable(this);
import io.grpc.internal.ServerStreamListener;
  }
    @GuardedBy("this")
  protected abstract void deliverCloseAbnormal(Status status);

          producingMessages = true;
    }
  }

      }
abstract class Inbound<L extends StreamListener> implements StreamListener.MessageProducer {
    return firstMessage != null || nextCompleteMessageEnd > 0;
  // ==========================

  @GuardedBy("this")
    @GuardedBy("this")
  // Message reassembly.
      if (index == firstQueuedTransactionIndex) {
        deliverCloseAbnormal(internalStatus);
  @Nullable
      }
  public synchronized String toString() {
    } catch (StatusException se) {
      TransactionData data = queuedTransactionData.remove(0);
        return false;
          + (stream != null ? "stream" : "array")
      }
      unregister();
  }
      }
    this.attributes = attributes;
          firstQueuedTransactionIndex += 1;
   */
      case PREFIX_DELIVERED:
    TransactionData(InputStream stream, byte[] block, int numBytes, boolean lastBlockOfMessage) {
  static final class ServerInbound extends Inbound<ServerStreamListener> {
 * Licensed under the Apache License, Version 2.0 (the "License");
        stream = new MultiMessageServerStream(this, outbound, attributes);
package io.grpc.binder.internal;
    return getClass().getSimpleName()
      case SUFFIX_DELIVERED:
            // We're waiting for the listener to consume messages. Nothing to do.
      int index = parcel.readInt();
        }
    }
      }
  private int firstQueuedTransactionIndex;
        stream = new SingleMessageServerStream(this, outbound, attributes);
    @Nullable final byte[] block;
  private final boolean messageAvailable() {
      super(transport, attributes, callId);
    return deliveryState == State.CLOSED;
          onDeliveryState(State.ALL_MESSAGES_DELIVERED);
          } else if (messageAvailable()) {
          } else {
import io.grpc.binder.InboundParcelablePolicy;
    }
        break;
          + numBytes
    int numBlocks = nextCompleteMessageEnd;
      outbound = this.outbound;
    }
      }
  }
      Status outboundStatus, Status internalStatus, boolean isOobFromRemote) {
      stream = assembleNextMessage();
      default:
  private final void deliverInternal() {
    lookForCompleteMessage();
   * Represents which data we've delivered to the gRPC listener.
  }
    @Nullable
      String methodName = parcel.readString();
      closeStatus = TransactionUtils.readStatus(flags, parcel);
      reportInboundSize(parcel.dataSize());

    @Override
          deliverSuffix();
  }
  @Nullable
    }
      statsTraceContext.streamClosed(closeStatus);
  final int callId;
            // can send the suffix.
    if (!isClosed()) {
    while (canDeliver()) {

  /**
    }
    } else {
      if (hasPrefix) {
        } else {
        message = new BlockInputStream(data.block);
    // (so we know which method is being called).
      } while (offset > queuedTransactionData.size());
          // This message was in order, and we haven't needed to queue anything yet.
  @GuardedBy("this")
      }
          }
    }
        + deliveryState
  }
    protected void deliverSuffix() {

      // Nothing to read.

  }
        checkNotNull(listener); // Is it ok to assume this will happen synchronously?
      }
    // We've delivered the suffix.
    switch (next) {
      message = new BlockInputStream(blocks, numBytes);

      case PREFIX_DELIVERED:
  // ======================================
  }
  abstract void handlePrefix(int flags, Parcel parcel) throws StatusException;
    this.listener = listener;
 *
        } else if (!suffixAvailable) {
    }
    InputStream stream = null;
    }
  // State of inbound data.

        onDeliveryState(State.ALL_MESSAGES_DELIVERED);

      queuedTransactionData.add(data);


        }

    if (stream != null) {
        break;
  protected abstract void deliverSuffix();
    protected void deliverSuffix() {
            current == State.INITIALIZED || current == State.UNINITIALIZED,
    synchronized (this) {

            return numRequestedMessages != 0;
    }
            "%s -> %s",
  private InputStream firstMessage;
   * status and trailers).
    }
        }

  @GuardedBy("this")
        + "/De="
        parcel.readByteArray(block);
    this.callId = callId;
        queuedTransactionData.add(null);
      // Don't re-enter.
  private int suffixTransactionIndex;
      stream = firstMessage;
          outbound.onTransportReady();
  @GuardedBy("this")
  /** Part of an unconsumed message. */
        return listener != null && suffixAvailable;
    statsTraceContext.inboundMessageRead(numReceivedMessages, numBytes, numBytes);
      this.countsForInUse = countsForInUse;
      boolean hasMessageData = TransactionUtils.hasFlag(flags, TransactionUtils.FLAG_MESSAGE_DATA);
    try {
        BinderTransport transport, Attributes attributes, int callId, boolean countsForInUse) {
      if (wasInitialized) {
        return;

        TransactionData data = queuedTransactionData.get(i);
      onDeliveryState(State.INITIALIZED);
  private final void closeAbnormal(
 *
  @GuardedBy("this")
      statsTraceContext.inboundUncompressedSize(inboundDataSize);
      if (data.stream != null) {
        statsTraceContext.streamClosed(internalStatus);
  protected L listener;

  // State of what we've delivered to gRPC.
    }
          break;
      try {
  }

      statsTraceContext.clientInboundHeaders(headers);
      stream = ParcelableInputStream.readFromParcel(parcel, getClass().getClassLoader());
    transport.unregisterInbound(this);
  protected final void onDeliveryState(State deliveryState) {
      case ALL_MESSAGES_DELIVERED:
    switch (deliveryState) {
        return;
import io.grpc.internal.StreamListener;

import io.grpc.StatusException;
    }


      if (numBytes > 0) {
  @GuardedBy("this")
   * delivery what we've sent.
    if (nextCompleteMessageEnd == 0) {
      do {

        } else if (!hasMessageData && !hasSuffix) {
    ClientInbound(
  @GuardedBy("this")

    }
      this.serverTransport = transport;
    boolean countsForInUse() {
    if (isClosed()) {
    }
      boolean hasSuffix = TransactionUtils.hasFlag(flags, TransactionUtils.FLAG_SUFFIX);
      listener.headersRead(headers);
    return stream;
    private final BinderServerTransport serverTransport;
    // On the client-side, this happens as soon as the start() method is called (almost
 * You may obtain a copy of the License at
        if (transport.isReady()) {
        break;
  private void handleMessageData(int flags, int index, Parcel parcel) throws StatusException {
    if (firstMessage != null) {
    }
        }
      Metadata headers = MetadataHelper.readMetadata(parcel, attributes);
    if (outbound != null) {
      Metadata headers = MetadataHelper.readMetadata(parcel, attributes);
        + "]";
      }
  // ==========================
    // All messages have been received, and delivered to the listener.
        if (queuedTransactionData == null) {
  protected final boolean isClosed() {
      } else {
          break;
      firstMessage = null;
    @GuardedBy("this")
          closeAbnormal(se.getStatus());
  /** Deliver the suffix to gRPC. */
    // We've delivered the prefix data to the listener. On the client side, this means we've
        if (!isClosed()) {
    this.statsTraceContext = outbound.getStatsTraceContext();
        throw new AssertionError();

      this.block = block;

  }
      onDeliveryState(State.CLOSED);
 *
 * <p>Out-of-order messages are reassembled into their correct order.
        checkState(
    public String toString() {
        onDeliveryState(State.PREFIX_DELIVERED);
      Status status = serverTransport.startStream(stream, methodName, headers);
/*
    }

    } else {
  }
        if (data == null) {
      }
  // Updates to delivery.
            // already given the listener a MessageProducer.
        }
      }
        closeOutOfBand(TransactionUtils.readStatus(flags, parcel));
      int startPos = parcel.dataPosition();
        firstMessage = (stream != null) ? stream : new BlockInputStream(block);
    // as INITIALIZED (since we initialize only by delivering the prefix).
      if (!isClosed()) {
    Outbound outbound = null;
    @GuardedBy("this")
    @Override
  boolean countsForInUse() {
  @GuardedBy("this")
      if (policy == null || !policy.shouldAcceptParcelableMessages()) {

    } else {
  // ==========================
  private boolean suffixAvailable;
   * data of zero or more request (or response) messages, and a suffix (possibly including a close
  final void deliver() {
    final int numBytes;
            // There are no messages available. Return true if that's the last of them, because we
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
        // Fall-through.
    protected void handleSuffix(int flags, Parcel parcel) {
      for (int i = 0; i < numBlocks; i++) {
        suffixAvailable = true;
        onDeliveryState(State.CLOSED);
      listener = this.listener;
      lookForCompleteMessage();
  @GuardedBy("this")
    // We're attached to a BinderStream instance and we have a listener we can report to.
  private boolean producingMessages;
  @GuardedBy("this")

          if (data.lastBlockOfMessage) {
  }
  @SuppressWarnings("fallthrough")
    protected void deliverCloseAbnormal(Status status) {
      InboundParcelablePolicy policy = attributes.get(BinderTransport.INBOUND_PARCELABLE_POLICY);
    closeAbnormal(Status.CANCELLED, status, false);
      if ((flags & TransactionUtils.FLAG_EXPECT_SINGLE_MESSAGE) != 0) {
    void onCloseSent(Status status) {
    StreamListener listener = null;
  }
 * Unless required by applicable law or agreed to in writing, software
      if (TransactionUtils.hasFlag(flags, TransactionUtils.FLAG_OUT_OF_BAND_CLOSE)) {
   * Each rpc transmits (or receives) a prefix (including headers and possibly a method name), the
import io.grpc.internal.StatsTraceContext;
      if (status.isOk()) {
    closeAbnormal(status, status, true);
  enum State {
            reportInboundMessage(numBytes);
      }
  @GuardedBy("this")
    switch (deliveryState) {
    }

      Outbound.ServerOutbound outbound =
  }
          queuedTransactionData.remove(0);
        throw new AssertionError();
  // Values set when we're initialized.
    // We aren't yet connected to a BinderStream instance and listener. Due to potentially
          return;
  }
        break;
  private boolean delivering;
    }
  }
            .asException();
  final void init(Outbound outbound, L listener) {
      listener.onReady();
    deliver();
 */
        + "[SfxA="
  protected final BinderTransport transport;
  private void reportInboundMessage(int numBytes) {
    byte[] block = null;
      } else {
      this.lastBlockOfMessage = lastBlockOfMessage;
      if (receivedAllTransactions()) {
 * limitations under the License.
        numBytes += blocks[i].length;
    }
        + "/Lis="
      default:
          onDeliveryState(State.SUFFIX_DELIVERED);

    int numBytes = 0;
  final void unregister() {
    firstQueuedTransactionIndex += numBlocks;
      if (hasMessageData) {
    }
  protected final Attributes attributes;
    this.transport = transport;
          if (producingMessages) {
            .withDescription("Parcelable messages not allowed")
      }
  @GuardedBy("this")
    @GuardedBy("this")
  @GuardedBy("this")
   *

    int numBytes = 0;

    int numBytes = 0;
        // Partial message. Ensure we have a message assembler.

    @Override
  @GuardedBy("this")

import com.google.errorprone.annotations.concurrent.GuardedBy;
        checkState(current == State.ALL_MESSAGES_DELIVERED, "%s -> %s", current, next);
    }
          serverTransport.createStatsTraceContext(methodName, headers);
            return receivedAllTransactions();
        + "/Msg="
  @GuardedBy("this")
      case INITIALIZED:
 *
    PREFIX_DELIVERED,
  }
  }

    return message;
    INITIALIZED,
  // ======================================
  private final void closeOutOfBand(Status status) {
    CLOSED
 * to the stream listener.
      deliver();
    ALL_MESSAGES_DELIVERED,
      }

    private Status closeStatus;
    }

import android.os.Parcel;
      for (int i = 0; i < queuedTransactionData.size(); i++) {
  private ArrayList<TransactionData> queuedTransactionData;
  }
    this.deliveryState = deliveryState;
        return false;
        closeAbnormal(status);

  }
  }
    protected void handleSuffix(int flags, Parcel parcel) throws StatusException {
        transport.sendOutOfBandClose(callId, outboundStatus);
    inboundDataSize += size;
      }
    if ((flags & TransactionUtils.FLAG_MESSAGE_DATA_IS_PARCELABLE) != 0) {
    @GuardedBy("this")
        }
        break;
  @GuardedBy("this")
      return;
      lookForCompleteMessage();
      if (wasInitialized) {
import io.grpc.Metadata;

  @GuardedBy("this")
        // Shortcut for when we receive a single message in one transaction.

  @GuardedBy("this")
    }
          new Outbound.ServerOutbound(serverTransport, callId, statsTraceContext);
  abstract void handleSuffix(int flags, Parcel parcel) throws StatusException;
 * Handles incoming binder transactions for a single stream, turning those transactions into calls
  private static final class TransactionData {

          listener.onReady();

  @Override
      }
  private int numRequestedMessages;


  @GuardedBy("this")
      statsTraceContext.clientInboundTrailers(trailers);
  protected Outbound outbound;
      byte[][] blocks = new byte[numBlocks][];
  @GuardedBy("this")
    @Override
        synchronized (this) {




  final void closeOnCancel(Status status) {
      numBytes = data.numBytes;
  private int numReceivedMessages;
   * <p>This enum represents those stages, for both availability (what we've been given), and
      int flags = parcel.readInt();
      listener.closed(status);
            return;
  }
        checkState(firstMessage == null);
        + suffixAvailable
      statsTraceContext.inboundWireSize(inboundDataSize);
