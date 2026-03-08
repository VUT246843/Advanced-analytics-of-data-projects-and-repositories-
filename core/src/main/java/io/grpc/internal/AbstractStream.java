          statsTraceCtx,
    protected void setFullStreamDecompressor(GzipInflatingBuffer fullStreamDecompressor) {
        this.onReadyThreshold = numBytes;

  public final void writeMessage(InputStream message) {

  @Override
    private void onSendingBytes(int numBytes) {
 * See the License for the specific language governing permissions and

      notifyIfReady();
     * DEFAULT_ONREADY_THRESHOLD, {@link StreamListener#onReady()} will be called.
  protected final void endOfMessages() {
        return allocated && numSentBytesQueued < onReadyThreshold && !deallocated;
    }
public abstract class AbstractStream implements Stream {
      }


  /**
 *
  public final void setCompressor(Compressor compressor) {
import com.google.common.annotations.VisibleForTesting;
     * Indicates the stream has been created on the connection. This implies that the stream is no
      }
      }
   * Event handler to be called by the subclass when a number of bytes are being queued for sending


      boolean doNotify;

   * {@link #isReady()} will return false. A stream may ignore this property if
        StatsTraceContext statsTraceCtx,
     */
   * (except for private interactions with {@code AbstractStream}).
     *
     */
   * to the remote endpoint.
      this.statsTraceCtx = checkNotNull(statsTraceCtx, "statsTraceCtx");
  protected abstract Framer framer();
   * A hint to the stream that specifies how many bytes must be queued before
  protected abstract TransportState transportState();
     */
    }
        }
    }
    @GuardedBy("onReadyLock")
    }
   */
      if (doNotify) {
      if (!framer().isClosed()) {
 * distributed under the License is distributed on an "AS IS" BASIS,
     * thread, since the listener may be called back directly.
     * A hint to the stream that specifies how many bytes must be queued before
        deframeFailed(t);
    framer().setCompressor(checkNotNull(compressor, "compressor"));
    /**
    private final Object onReadyLock = new Object();
   */
    transportState().optimizeForDirectExecutor();
/*
   * any messages are set.
   */
        deframer.close();
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.perfmark.PerfMark;
    private final MessageDeframer rawDeframer;
      deframer.setDecompressor(decompressor);

     * The number of bytes currently queued, waiting to be sent. When this falls below
    /**
      deframer = this.rawDeframer;
    @Override

     * Event handler to be called by the subclass when the stream's headers have passed any
     * Very rarely used. Prefer stream.request() instead of this; this method is only necessary if
   * unsupported. This may only be set during stream initialization before
  /**
import io.grpc.Compressor;
      this.transportTracer = checkNotNull(transportTracer, "transportTracer");
      boolean doNotify;
  private static final Logger log = Logger.getLogger(AbstractStream.class.getName());
                  + "details: allocated/deallocated:{0}/{3}, sent queued: {1}, ready thresh: {2}",
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.Codec;
      onReadyThreshold = DEFAULT_ONREADY_THRESHOLD;
   * Stream state as used by the transport. This should only be called from the transport thread
import io.perfmark.Link;
          transportTracer);
     * implicitly by {@link AbstractClientStream} and {@link AbstractServerStream}.
import io.grpc.Decompressor;
        numSentBytesQueued += numBytes;
    }
    }
     * longer limited by MAX_CONCURRENT_STREAMS.

     */
     */
 * you may not use this file except in compliance with the License.
  public void optimizeForDirectExecutor() {
    public void messagesAvailable(StreamListener.MessageProducer producer) {
      deframer.setMaxInboundMessageSize(maxSize);
        checkState(!allocated, "Already allocated");
    transportState().onSendingBytes(numBytes);
     */
  }
    }
  /**
import java.io.InputStream;

      }
     *
    protected final void setDecompressor(Decompressor decompressor) {
        }
    private void requestMessagesFromDeframer(final int numMessages) {



   * transport state.
     */
     */
     * Called to parse a received frame and attempt delivery of any completed messages. Must be
      } catch (Throwable t) {
      } else {
    private final StatsTraceContext statsTraceCtx;
    private boolean isReady() {
package io.grpc.internal;
      synchronized (onReadyLock) {
    }
     *
  }
    protected abstract StreamListener listener();
  public final void setMessageCompression(boolean enable) {
     */
    /**
     */
    @GuardedBy("onReadyLock")
            deframeFailed(t);
  @Override
    checkNotNull(message, "message");
    private int onReadyThreshold;
    framer().setMessageCompression(enable);
    }
import com.google.errorprone.annotations.concurrent.GuardedBy;
    /**
    protected TransportState(
 *
    private boolean allocated;
    }
     *
 * Copyright 2014 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
        int maxMessageSize,
            PerfMark.linkIn(link);
import java.util.logging.Logger;
 * You may obtain a copy of the License at
      // TODO(#7168): use MigratingThreadDeframer when enabling retry doesn't break.
        return deallocated;
 *
     * endpoint. May call back the listener's {@link StreamListener#onReady()} handler if
     * appropriate.  This must be called from the transport thread, since the listener may be called
        @Override public void run() {
        allocated = true;
    }

      synchronized (onReadyLock) {
          log.log(Level.FINEST,
import java.util.logging.Level;
    }
     * Override this method to provide a stream listener.
     * {@link #isReady()} will return false. A stream may ignore this property if
    private final TransportTracer transportTracer;
     * Indicates that the stream no longer exists for the transport. Implies that the application
      }
      this.rawDeframer = new MessageDeframer(
     * a stream is not available.
      }
          }
    protected TransportTracer getTransportTracer() {
      deframer = new ApplicationThreadDeframer(this, this, rawDeframer);
   * (half closure on client; closure on server).
    @VisibleForTesting

      try {
  public final void flush() {
  protected final void onSendingBytes(int numBytes) {

          maxMessageSize,
     *
     * The default number of queued bytes for a given stream, below which
              "Stream not ready so skip notifying listener.\n"
      }
    }
  }
    /**
    /**

import static com.google.common.base.Preconditions.checkNotNull;

      rawDeframer.setFullStreamDecompressor(fullStreamDecompressor);
      if (deframer instanceof ThreadOptimizedDeframer) {
}
      }
          } catch (Throwable t) {
      if (stopDelivery) {
    if (!framer().isClosed()) {



  }
      }
  }
    private Deframer deframer;
   */
import static com.google.common.base.Preconditions.checkState;
        deframer.deframe(frame);
    /**
    /**
     */
     * queued messages have been delivered.
   * Obtain the transport state corresponding to this stream. Each stream must have its own unique
        deallocated = true;
          deframer.request(numMessages);

        if (!doNotify && log.isLoggable(Level.FINEST)) {
  protected void setOnReadyThreshold(int numBytes) {
    }
      framer().flush();
      }

     * @param numBytes The number of bytes that must be queued. Must be a
              new Object[] {allocated, numSentBytesQueued, onReadyThreshold, deallocated});
    }
    @VisibleForTesting
     *                 positive integer.


     * Event handler to be called by the subclass when a number of bytes has been sent to the remote
    try {
    final void optimizeForDirectExecutor() {
      GrpcUtil.closeQuietly(message);
      }
    private void notifyIfReady() {
        boolean belowThresholdBefore = numSentBytesQueued < onReadyThreshold;
     * thread.
        TransportTracer transportTracer) {
        numSentBytesQueued -= numBytes;

     */
  }
  /**
        doNotify = isReady();
     * StreamListener#onReady()} handler if appropriate. This must be called from the transport
    /**
     */
    /**

     * back directly.
    protected final void onStreamDeallocated() {
    /**
        return;
     * Closes the deframer and frees any resources. After this method is called, additional calls

   * @param numBytes The number of bytes that must be queued. Must be a
 * The stream and stream state as used by the application. Must only be called from the sending
      }
    return transportState().isReady();
      }

   *
    public static final int DEFAULT_ONREADY_THRESHOLD = 32 * 1024;
    @SuppressWarnings("this-escape")
        notifyIfReady();

      synchronized (onReadyLock) {
      synchronized (onReadyLock) {
   *                 positive integer.
        doNotify = !belowThresholdBefore && belowThresholdAfter;
 * limitations under the License.


     * <p>When {@code stopDelivery} is false, the deframer will wait to close until any already
/**
    private boolean deallocated;
    public final void onSentBytes(int numBytes) {
  @Override
    }
        }
    }
     * <p>The deframer will invoke {@link #deframerClosed(boolean)} upon closing.
        boolean belowThresholdAfter = numSentBytesQueued < onReadyThreshold;
    } finally {
  @Override
    protected final void deframe(final ReadableBuffer frame) {
    transportState().requestMessagesFromDeframer(numMessages);
    /**
     * <p>This does not generally need to be called explicitly by the transport, as it is handled
    /**
 */
   */

    }
      implements ApplicationThreadDeframer.TransportExecutor, MessageDeframer.Listener {
     * sending to the remote endpoint.
      synchronized (onReadyLock) {
     * @param stopDelivery interrupt pending deliveries and close immediately
     * Called to request the given number of messages from the deframer. May be called from any

    framer().close();
     * Event handler to be called by the subclass when a number of bytes are being queued for
     * @param numBytes the number of bytes being sent.
        framer().writePayload(message);
  }
  @Override
    protected void onStreamAllocated() {
     *
  @Override

 * application thread.
     * connection flow control (i.e., MAX_CONCURRENT_STREAMS). It may call the listener's {@link

     */
        listener().onReady();
      synchronized (onReadyLock) {
import io.perfmark.TaskCloseable;
    @GuardedBy("onReadyLock")
      listener().messagesAvailable(producer);

  }
      }
  }
      if (doNotify) {

    /**
      checkState(listener() != null);

   * Closes the underlying framer. Should be called when the outgoing stream is gracefully closed
    protected final void closeDeframer(boolean stopDelivery) {
        checkState(allocated,
      return transportTracer;
  @Override
   *
    void setOnReadyThreshold(int numBytes) {
  /** The framer to use for sending messages. */
  }
     * should be discouraged from sending, because doing so would have no effect.
            "onStreamAllocated was not called, but it seems the stream is active");
        try (TaskCloseable ignore = PerfMark.traceTask("AbstractStream.request")) {
        deframer.closeWhenComplete();
    final void setMaxInboundMessageSize(int maxSize) {
    }
    public final StatsTraceContext getStatsTraceContext() {
    protected boolean isStreamDeallocated() {
     * will have no effect.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
          this,
     * @param numBytes the number of bytes that were sent.
     * {@link StreamListener#onReady()} will be called.
    }
  public final void request(int numMessages) {
     * AbstractStream#isReady()} to return {@code false} from this point forward.
    transportState().setOnReadyThreshold(numBytes);
      final Link link = PerfMark.linkOut();
      class RequestRunnable implements Runnable {
      }
  /**
      synchronized (onReadyLock) {
    }
     * Notify that the stream does not exist in a usable state any longer. This causes {@link
   * @param numBytes the number of bytes being sent.
 */
      deframer = rawDeframer;
      return statsTraceCtx;
      runOnTransportThread(new RequestRunnable());
      synchronized (onReadyLock) {
          Codec.Identity.NONE,
    private int numSentBytesQueued;
    public final void requestMessagesFromDeframerForTesting(int numMessages) {
     * unsupported. This may only be set before any messages are sent.
  public abstract static class TransportState
      requestMessagesFromDeframer(numMessages);
  public boolean isReady() {
  }
          try (TaskCloseable ignore = PerfMark.traceTask("AbstractStream.request")) {
     *
      rawDeframer.setListener(this);
            deframer.request(numMessages);
     * called from the transport thread.
    @GuardedBy("onReadyLock")

