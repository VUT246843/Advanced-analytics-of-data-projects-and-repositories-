          private void runInternal() {
    }
      headers.put(MESSAGE_ACCEPT_ENCODING_KEY, advertisedEncodings);
  private CompressorRegistry compressorRegistry = CompressorRegistry.getDefaultInstance();
  }
              InputStream message;
  public void cancel(@Nullable String message, @Nullable Throwable cause) {


    }
            if (exceptionStatus != null) {

import com.google.common.base.MoreObjects;
        public void runInContext() {
import io.perfmark.Tag;
  private final boolean unaryRequest;
        remainingNanos = 0;
    private final boolean contextIsDeadlineSource;
  static void prepareHeaders(
    halfCloseCalled = true;
        public void runInContext() {

        }
                  Status.CANCELLED.withCause(t).withDescription("Failed to read message."));
    }
        }
    public void messagesAvailable(final MessageProducer producer) {
  private void cancelInternal(@Nullable String message, @Nullable Throwable cause) {
          }
      if (hasDeadline && contextIsDeadlineSource
    this.unaryRequest = method.getType() == MethodType.UNARY
    // See https://github.com/grpc/grpc-java/issues/368
    stream.setMessageCompression(enabled);
        final Link link = PerfMark.linkOut();
            // Ideally exceptionStatus == savedStatus, as exceptionStatus was passed to cancel().
                Status.INTERNAL.withDescription(
    this.context = Context.current();
      // Context is already cancelled so no need to create a real stream, just notify the observer
                new Metadata());
            try (TaskCloseable ignore =
  interface ClientStreamProvider {
        buf.append(" ");

        @Override
import io.grpc.Context.CancellationListener;
      stream = NoopClientStream.INSTANCE;
/**

    @Override
      observer.onClose(status, trailers);
          // If the channel has been terminated, we don't need to schedule an extra task.
    private final boolean hasDeadline;
    if (info.timeoutNanos != null) {
      context.addListener(this, directExecutor());

    void tearDown() {
      return;
        Status status = Status.CANCELLED;

          // Replace trailers to prevent mixing sources of status and trailers.
    }
        hasDeadline = false;
      if (existingDeadline == null || newDeadline.compareTo(existingDeadline) < 0) {
    this.clientStreamProvider = clientStreamProvider;
      ClientStreamTracer[] tracers =
    try (TaskCloseable ignore = PerfMark.traceTask("ClientCall.sendMessage")) {

          try (TaskCloseable ignore = PerfMark.traceTask("ClientCall$Listener.onClose")) {
    // For unary requests, we don't flush since we know that halfClose should be coming soon. This
            try (TaskCloseable ignore = PerfMark.traceTask("ClientCall$Listener.headersRead")) {
            closeObserver(observer, status, trailers);
    }
            PerfMark.attachTag(tag);
        if (cause != null) {
    // Delay any sources of cancellation after start(), because most of the transports are broken if
      ClientStreamProvider clientStreamProvider,
      // will be no further callbacks. We set the status here and overwrite the onClose() details
    checkState(!halfCloseCalled, "call already half-closed");
    }

  @Override

    if (deadline0 == null) {
        stream.cancel(formatDeadlineExceededStatus());
    } catch (RuntimeException e) {
          status = status.withDescription(message);
                }
    private volatile boolean tearDownCalled;
    boolean contextIsDeadlineSource = effectiveDeadline != null

  private ClientStream stream;
        hasDeadline = true;
      stream = new FailingClientStream(DEADLINE_EXCEEDED.withDescription(description), tracers);

 *
    this.tag = PerfMark.createTag(method.getFullMethodName(), System.identityHashCode(this));
                  throw t;
        && effectiveDeadline.equals(context.getDeadline());
      }
      MethodDescriptor<ReqT, RespT> method, Executor executor, CallOptions callOptions,

    }
  }
import static com.google.common.base.Preconditions.checkArgument;
import java.util.concurrent.ScheduledExecutorService;
    }
    if (message == null && cause == null) {
          Metadata trailers = savedTrailers;
    cancelCalled = true;
          }
          HeadersRead() {
    }
  private void sendMessageInternal(ReqT message) {

        stream.cancel(status);

      } else {
        || method.getType() == MethodType.SERVER_STREAMING;
    try {
        }
            closeObserver(


import static com.google.common.base.Preconditions.checkState;
          }
    this.fullStreamDecompression = fullStreamDecompression;

      // Since each RPC can have its own executor, we can only call onClose() when we are sure there
import static io.grpc.Contexts.statusFromCancelled;
    if (info == null) {
          status = cancellationHandler.formatDeadlineExceededStatus();
    @Override

    }
    }
  private void applyMethodConfig() {
        closedInternal(status, rpcProgress, trailers);
              PerfMark.attachTag(tag);
import static io.grpc.internal.GrpcUtil.CONTENT_ENCODING_KEY;

        if (deadline.isExpired()) {
import java.nio.charset.Charset;
    checkState(stream != null, "Not started");
    public ClientStreamListenerImpl(Listener<RespT> observer) {
import java.util.Locale;

      if (tearDownCalled) {
  /**
    }
    }
    return this;
      PerfMark.attachTag(tag);
  }
    }
          public void runInContext() {
 * Copyright 2014 The gRPC Authors
      callOptions =
    @Override
        stream.appendTimeoutInsight(insight);
    this.method = method;
  public void halfClose() {
import io.grpc.internal.ManagedChannelServiceConfig.MethodInfo;
      log.log(Level.WARNING, "Exception thrown by onClose() in ClientCall", ex);
      stream.optimizeForDirectExecutor();
            }
    @Override
        callOptions =
                    String.format("Unable to find compressor by name %s", compressorName)),
  @Override
      stream.setAuthority(callOptions.getAuthority());
     * Cancels call and schedules onClose() notification. May only be called from the application
  }
          try {
            super(context);
    }
 * limitations under the License.
    try {
 */
          @Override
  }
   * Provider of {@link ClientStream}s.
      // DelayedStream.cancel() is safe to call from a thread that is different from where the
import java.util.concurrent.ScheduledFuture;
    this.channelCallsTracer = channelCallsTracer;
  private final MethodDescriptor<ReqT, RespT> method;
          "ClientCall started after %s deadline was exceeded %.9f seconds ago. "
    }
      CallTracer channelCallsTracer,
                  observer.onMessage(method.parseResponse(message));
      // of cancellation via callback on the executor
    }
  }

      // If the new deadline is sooner than the existing deadline, swap them.
    }
            // provided by the server.
    checkState(!cancelCalled, "call was cancelled");
                message.close();

        }
            }
import io.grpc.DecompressorRegistry;
      if (existingLimit != null) {
import java.util.concurrent.CancellationException;
      DecompressorRegistry decompressorRegistry,

      }
          private void runInternal() {
        private void runInternal() {
  }
  public String toString() {
      Metadata headers,
  }
        @Override

import io.grpc.Compressor;
    } catch (Error e) {
      stream.flush();
              PerfMark.linkIn(link);
        Metadata headers,
    }
          @Override
          }
import static io.grpc.Status.DEADLINE_EXCEEDED;
    }

      }
            super(context);
    }
          }
  private final class CancellationHandler implements Runnable, CancellationListener {
  @Override
      return;

    // they receive cancel before start. Issue #1343 has more details
import static com.google.common.util.concurrent.MoreExecutors.directExecutor;
      try (TaskCloseable ignore = PerfMark.traceTask("ClientStreamListener.closed")) {
      return DEADLINE_EXCEEDED.withDescription(buf.toString());

    checkState(!cancelCalled, "call was cancelled");
      buf.append(contextIsDeadlineSource ? "Context" : "CallOptions");
      buf.append(String.format(Locale.US, ".%09d", nanos));
        }

      }
 * Implementation of {@link ClientCall}.
  private final CallTracer channelCallsTracer;
  @Nullable

      stream.cancel(Status.CANCELLED.withCause(e).withDescription("Failed to stream message"));
  private static final byte[] FULL_STREAM_DECOMPRESSION_ENCODINGS
            }
            channelCallsTracer.reportCallEnded(status.isOk());
    checkNotNull(headers, "headers");
        if (message != null) {
  }
    headers.discardAll(CONTENT_LENGTH_KEY);
    headers.discardAll(CONTENT_ACCEPT_ENCODING_KEY);
  @Nullable
    if (effectiveDeadline != null) {
  private static Deadline min(@Nullable Deadline deadline0, @Nullable Deadline deadline1) {
      }
import java.util.logging.Logger;
      stream.cancel(Status.CANCELLED.withDescription("Client sendMessage() failed with Error"));
        final class StreamOnReady extends ContextRunnable {
      stream.setFullStreamDecompression(fullStreamDecompression);
  private static final Logger log = Logger.getLogger(ClientCallImpl.class.getName());


      if (stream instanceof RetriableStream) {
        callOptions = callOptions.withMaxOutboundMessageSize(info.maxOutboundMessageSize);
    CancellationHandler(Deadline deadline, boolean contextIsDeadlineSource) {
    if (callOptions.getAuthority() != null) {
            // Replace trailers to prevent mixing sources of status and trailers.
          }
  }
import io.grpc.InternalConfigSelector;
        tearDown();
        Context context);
      }
          closeObserver(finalObserver, statusFromCancelled(context), new Metadata());


      }
      PerfMark.attachTag(tag);
  private boolean halfCloseCalled;
          cancellationHandler.remainingNanos / NANO_TO_SECS,
    }
  ClientCallImpl<ReqT, RespT> setDecompressorRegistry(DecompressorRegistry decompressorRegistry) {
import io.grpc.MethodDescriptor;
              exceptionThrown(
  private Deadline effectiveDeadline() {
      // TODO(zdapeng): remove this arg
  }
    if (advertisedEncodings.length != 0) {
        buf.append('-');
          cancellationHandler.tearDown();
      Deadline newDeadline = Deadline.after(info.timeoutNanos, TimeUnit.NANOSECONDS);
    if (stream != null) {
      // stream is created.
        }
            // cancellation occurred. Since other calls like onMessage() will throw away data if

 * Licensed under the Apache License, Version 2.0 (the "License");
      if (method.getType().clientSendsOneMessage()) {
    }
            runInternal();
      checkArgument(numMessages >= 0, "Number requested must be non-negative");
      Deadline existingDeadline = callOptions.getDeadline();

    return min(callOptions.getDeadline(), context.getDeadline());
              PerfMark.linkIn(link);

        // When the server's deadline expires, it can only reset the stream with CANCEL and no
  @VisibleForTesting
    // SerializingExecutor. This is purely for performance reasons.
            trailers = new Metadata();
        // description. Since our timer may be delayed in firing, we double-check the deadline and
      } else {
    private final long remainingNanos;
    headers.discardAll(CONTENT_ENCODING_KEY);
    // TODO(carl-mastrangelo): consider moving this construction to ManagedChannelImpl.
    }
      if (stream != null) {
      }
    byte[] advertisedEncodings =
  @Override
import io.grpc.InternalDecompressorRegistry;
  private CallOptions callOptions;
      long seconds = Math.abs(remainingNanos) / TimeUnit.SECONDS.toNanos(1);
  }
          }
    private volatile ScheduledFuture<?> deadlineCancellationFuture;
  public void setMessageCompression(boolean enabled) {
  private void halfCloseInternal() {
    private Status exceptionStatus;
 * Unless required by applicable law or agreed to in writing, software
import java.util.concurrent.TimeoutException;
            // exceptionStatus != null, it is semantically essential that we _not_ use a status
    // allows us to piggy-back the END_STREAM=true on the last message frame without opening the
      PerfMark.attachTag(tag);
        return;
    void setUp() {
    }
  private class ClientStreamListenerImpl implements ClientStreamListener {
import static io.grpc.internal.GrpcUtil.CONTENT_LENGTH_KEY;
      if (tearDownCalled) {
    // possibility of broken applications forgetting to call halfClose without noticing.
      stream = clientStreamProvider.newStream(method, callOptions, headers, context);
  private final boolean callExecutorIsDirect;
      callExecutorIsDirect = false;
            }
      @Nullable InternalConfigSelector configSelector) {
          // If the context has the effective deadline, we don't need to schedule an extra task.
import static io.grpc.internal.GrpcUtil.MESSAGE_ACCEPT_ENCODING_KEY;
    if (halfCloseCalled) {
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.Metadata;
        }
      }
      }
          info.waitForReady ? callOptions.withWaitForReady() : callOptions.withoutWaitForReady();
  private DecompressorRegistry decompressorRegistry = DecompressorRegistry.getDefaultInstance();
        }
  }
      this.callExecutor = new SerializeReentrantCallsDirectExecutor();
    // If we know that the executor is a direct executor, we don't need to wrap it with a
        retriableStream.sendMessage(message);
    }
    this.deadlineCancellationExecutor = deadlineCancellationExecutor;
        final class MessagesAvailable extends ContextRunnable {
        buf.append(insight);
      long nanos = Math.abs(remainingNanos) % TimeUnit.SECONDS.toNanos(1);
      }
      compressor = compressorRegistry.lookupCompressor(compressorName);

      }
      Deadline deadline = effectiveDeadline();
    public void headersRead(final Metadata headers) {

      stream.cancel(status);
 *     http://www.apache.org/licenses/LICENSE-2.0
    @Override
          }

          Status status = savedStatus;
  }
                Math.min(existingLimit, info.maxOutboundMessageSize));
          public void runInContext() {
      Integer existingLimit = callOptions.getMaxOutboundMessageSize();
    } else {
      }
        callExecutor.execute(new MessagesAvailable());
    return Attributes.EMPTY;
    checkState(!halfCloseCalled, "call was half-closed");
import io.grpc.Context;
  ClientCallImpl<ReqT, RespT> setCompressorRegistry(CompressorRegistry compressorRegistry) {
            }
    } catch (RuntimeException ex) {
        callExecutor.execute(new ClosedByNotFoundCompressor());
  @Override
      if (existingLimit != null) {
      if (hasDeadline
              PerfMark.attachTag(tag);
    cancellationHandler = new CancellationHandler(effectiveDeadline, contextIsDeadlineSource);
      PerfMark.attachTag(tag);
              observer.onReady();
      startInternal(observer, headers);
    // May be called multiple times, and race with setUp()
      ScheduledExecutorService deadlineCancellationExecutor,
  }
      } else {
      try (TaskCloseable ignore = PerfMark.traceTask("ClientStreamListener.onReady")) {
      checkState(stream != null, "Not started");
    Deadline effectiveDeadline = effectiveDeadline();
      callExecutorIsDirect = true;
        InsightBuilder insight = new InsightBuilder();
            callOptions.withMaxOutboundMessageSize(
          status = status.withCause(cause);
            callOptions.withMaxInboundMessageSize(
        final Listener<RespT> finalObserver = observer;
    this.compressorRegistry = compressorRegistry;
  public Attributes getAttributes() {
  private final Context context;


    if (callExecutorIsDirect) {
        return;

      this.contextIsDeadlineSource = contextIsDeadlineSource;
          GrpcUtil.getClientStreamTracers(callOptions, headers, 0,
      Long nameResolutionDelay = callOptions.getOption(NAME_RESOLUTION_DELAYED);
      stream.setMaxInboundMessageSize(callOptions.getMaxInboundMessageSize());
        final Link link = PerfMark.linkOut();
      buf.append("s. ");

        RetriableStream<ReqT> retriableStream = (RetriableStream<ReqT>) stream;
    if (fullStreamDecompression) {
          @Override
    }
        deadlineCancellationFuture = deadlineCancellationExecutor.schedule(

  private final Executor callExecutor;
    public void onReady() {
        callOptions =
      buf.append(" deadline exceeded after ");
      }
import io.grpc.Deadline;
    if (!unaryRequest) {
            try {
          }
          ClosedByNotFoundCompressor() {
import static io.grpc.internal.GrpcUtil.MESSAGE_ENCODING_KEY;
  private boolean cancelCalled;
        final Link link = PerfMark.linkOut();
    return this;
    public void cancelled(Context context) {
        PerfMark.attachTag(tag);

      tearDownCalled = true;

import javax.annotation.Nullable;
      throw e;
                     PerfMark.traceTask("ClientCall$Listener.messagesAvailable")) {
 *
          nameResolutionDelay == null ? 0 : nameResolutionDelay / NANO_TO_SECS);
        final class HeadersRead extends ContextRunnable {
import io.grpc.CompressorRegistry;
    checkNotNull(observer, "observer");
        }

      stream.setMaxOutboundMessageSize(callOptions.getMaxOutboundMessageSize());
  private final ScheduledExecutorService deadlineCancellationExecutor;

      try (TaskCloseable ignore = PerfMark.traceTask("ClientStreamListener.messagesAvailable")) {
    return stream.isReady();
  ClientCallImpl<ReqT, RespT> setFullStreamDecompression(boolean fullStreamDecompression) {
      }
    Compressor compressor;
      boolean fullStreamDecompression) {

            if (exceptionStatus != null) {
        }
      callExecutor.execute(new StreamClosed());
      this.observer = checkNotNull(observer, "observer");
    // Propagate the context from the thread which initiated the call to all callbacks.
    boolean deadlineExceeded = effectiveDeadline != null && cancellationHandler.remainingNanos <= 0;
    }
    stream.setCompressor(compressor);
    try (TaskCloseable ignore = PerfMark.traceTask("ClientCall.cancel")) {
  public void start(Listener<RespT> observer, Metadata headers) {
    this.decompressorRegistry = decompressorRegistry;
    checkState(stream != null, "Not started");
    } finally {
 *
        // Race detected! Re-run to make sure the future is cancelled and context listener removed
      final Listener<RespT> finalObserver = observer;
    }
      }
     */
      cancelInternal(message, cause);
            }
          private void runInternal() {
        deadlineCancellationFuture.cancel(false);
      return false;
    if (executor == directExecutor()) {
  ClientCallImpl(
import java.util.logging.Level;
      return deadline1;
      } else {
            try (TaskCloseable ignore = PerfMark.traceTask("ClientCall$Listener.onReady")) {
      if (status.getCode() == Status.Code.CANCELLED && deadline != null) {
        @SuppressWarnings("unchecked")
      String deadlineName = contextIsDeadlineSource ? "Context" : "CallOptions";
          status = status.withDescription("Call cancelled without message");
      final class StreamClosed extends ContextRunnable {
package io.grpc.internal;
      if (compressor == null) {
 */
    @Override
  public boolean isReady() {
    PerfMark.event("ClientCall.<init>", tag);
      }
          @Override
      PerfMark.attachTag(tag);
      final Status savedStatus = status;
  public void request(int numMessages) {
  private void startInternal(Listener<RespT> observer, Metadata headers) {
    stream.setDecompressorRegistry(decompressorRegistry);
      stream.request(numMessages);
        }
      Long nsDelay = callOptions.getOption(NAME_RESOLUTION_DELAYED);
    return deadline0.minimum(deadline1);
    }
    try (TaskCloseable ignore = PerfMark.traceTask("ClientCall.start")) {
    }
      return;
    try (TaskCloseable ignore = PerfMark.traceTask("ClientCall.request")) {
            }
      cause = new CancellationException("Cancelled without a message or cause");
  @Override
    private void exceptionThrown(Status status) {
    }
                  Status.CANCELLED.withCause(t).withDescription("Failed to call onReady."));
      Compressor compressor,
    }
  @Override

  }
                  GrpcUtil.closeQuietly(message);
  @Override
    stream.start(new ClientStreamListenerImpl(observer));
              exceptionThrown(
    headers.discardAll(MESSAGE_ACCEPT_ENCODING_KEY);
            new LogExceptionRunnable(this), remainingNanos, TimeUnit.NANOSECONDS);
        Status status, @SuppressWarnings("unused") RpcProgress rpcProgress, Metadata trailers) {
        CallOptions callOptions,
import io.perfmark.TaskCloseable;
        callOptions = callOptions.withDeadline(newDeadline);
import io.grpc.Attributes;

    }
          && context.cancellationCause() instanceof TimeoutException) {
  }
    headers.discardAll(MESSAGE_ENCODING_KEY);
  private final Tag tag;
import io.grpc.MethodDescriptor.MethodType;
        cancellationHandler.tearDown();
      }
            PerfMark.linkIn(link);
    prepareHeaders(headers, decompressorRegistry, compressor, fullStreamDecompression);
import static io.grpc.internal.GrpcUtil.CONTENT_ACCEPT_ENCODING_KEY;
    }
  }
            // However the cancel is racy and this closed() may have already been queued when the
            }
    if (!deadlineExceeded) {
  }
      // stream was never successfully created or start has never been called.
    } else {
      = "gzip".getBytes(Charset.forName("US-ASCII"));
    return this;
  }
    }
              PerfMark.linkIn(link);
      }
      if (deadlineCancellationFuture != null) {
            super(context);
    channelCallsTracer.reportCallStarted();
      final Metadata savedTrailers = trailers;
 * you may not use this file except in compliance with the License.
      if (remainingNanos < 0) {
    private void closedInternal(
            super(context);

          }
        stream = NoopClientStream.INSTANCE;
    checkState(stream == null, "Already started");
            } catch (Throwable t) {
    checkState(!cancelCalled, "call was cancelled");
          } finally {
  @Override
            try {
import static io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED;
      stream.cancel(statusFromCancelled(context));
import io.grpc.Status;
    MethodInfo info = callOptions.getOption(MethodInfo.KEY);
    }
      }
      return;
    // Call options and context are immutable, so we don't need to cache the deadline.
final class ClientCallImpl<ReqT, RespT> extends ClientCall<ReqT, RespT> {
/*
        PerfMark.attachTag(tag);
      log.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", cause);
          if (exceptionStatus != null) {
                finalObserver,
              exceptionThrown(
    }
import static com.google.common.base.Preconditions.checkNotNull;
import io.grpc.ClientCall;
      Integer existingLimit = callOptions.getMaxInboundMessageSize();
              + "Name resolution delay %.9f seconds.", deadlineName,

        stream.writeMessage(method.streamRequest(message));
import io.grpc.CallOptions;
      sendMessageInternal(message);
            try {
  private boolean fullStreamDecompression;
    try {
    if (info.maxOutboundMessageSize != null) {
    }
    cancellationHandler.setUp();
      context.removeListener(this);
          }

        callOptions = callOptions.withMaxInboundMessageSize(info.maxInboundMessageSize);
  }

      if (deadline == null) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
              observer.onHeaders(headers);
import java.io.InputStream;
      exceptionStatus = status;
    try (TaskCloseable ignore = PerfMark.traceTask("ClientCall.halfClose")) {
    }
    applyMethodConfig();
  private void closeObserver(Listener<RespT> observer, Status status, Metadata trailers) {
              false, false);
      if (stream != null) {
    }
        callExecutor.execute(new StreamOnReady());

   */
      callExecutor.execute(new ClosedByContext());
    public void run() {

    if (context.isCancelled()) {
          nsDelay == null ? 0 : nsDelay / NANO_TO_SECS));
  }
        }

    return MoreObjects.toStringHelper(this).add("method", method).toString();

          }
              PerfMark.attachTag(tag);
              GrpcUtil.closeQuietly(producer);
  private static final double NANO_TO_SECS = 1.0 * TimeUnit.SECONDS.toNanos(1);
                Math.min(existingLimit, info.maxInboundMessageSize));
                try {
      // when it arrives.
      halfCloseInternal();
            }
    // Propagate later Context cancellation to the remote side.
    }
      }

import io.grpc.ClientStreamTracer;
                  Status.CANCELLED.withCause(t).withDescription("Failed to read headers"));
  }
      stream.cancel(formatDeadlineExceededStatus());

        PerfMark.attachTag(tag);
      this.callExecutor = new SerializingExecutor(executor);
          trailers = new Metadata();
      ScheduledFuture<?> deadlineCancellationFuture = this.deadlineCancellationFuture;
      try (TaskCloseable ignore = PerfMark.traceTask("ClientStreamListener.headersRead")) {
                } catch (Throwable t) {
            } catch (Throwable t) {

      class ClosedByContext extends ContextRunnable {
          public void runInContext() {
        return;
        remainingNanos = deadline.timeRemaining(TimeUnit.NANOSECONDS);
  public void sendMessage(ReqT message) {
    /**
    if (deadline1 == null) {
    if (info.maxInboundMessageSize != null) {
        PerfMark.attachTag(tag);
        return;
      headers.put(MESSAGE_ENCODING_KEY, compressor.getMessageEncoding());
          }
import io.perfmark.Link;
    public void closed(Status status, RpcProgress rpcProgress, Metadata trailers) {

      }
        class ClosedByNotFoundCompressor extends ContextRunnable {
              while ((message = producer.next()) != null) {

 * See the License for the specific language governing permissions and
      compressor = Codec.Identity.NONE;
    Status formatDeadlineExceededStatus() {

import java.util.concurrent.Executor;
        MethodDescriptor<?, ?> method,
        StreamClosed() {
            if (exceptionStatus != null) {
          super(context);
    ClientStream newStream(
import io.grpc.Codec;
import com.google.common.annotations.VisibleForTesting;
      return deadline0;
            status = exceptionStatus;
              runInternal();
import io.perfmark.PerfMark;
    } else {
        ClosedByContext() {

      stream.setDeadline(effectiveDeadline);
import java.util.concurrent.TimeUnit;
      // Cancel is called in exception handling cases, so it may be the case that the
}
          public void runInContext() {
  private CancellationHandler cancellationHandler;
     * thread.
    if (compressor != Codec.Identity.NONE) {
    if (callOptions.getMaxOutboundMessageSize() != null) {
              runInternal();
          super(context);
    if (callOptions.getMaxInboundMessageSize() != null) {
    }
  }
      final Link link = PerfMark.linkOut();
      return stream.getAttributes();
 * You may obtain a copy of the License at
          }
              runInternal();
            } catch (Throwable t) {

        } else {
    stream.halfClose();
        callExecutor.execute(new HeadersRead());
    if (info.waitForReady != null) {
              return;
              GrpcUtil.closeQuietly(producer);
      if (cancellationHandler != null) {
    private final Listener<RespT> observer;
      String description = String.format(
      StringBuilder buf = new StringBuilder();
    final String compressorName = callOptions.getCompressor();
      buf.append(String.format(Locale.US, "Name resolution delay %.9f seconds.",
      }
              return;
              }
    if (fullStreamDecompression) {
    this.callOptions = callOptions;
      headers.put(CONTENT_ACCEPT_ENCODING_KEY, FULL_STREAM_DECOMPRESSION_ENCODINGS);
    }
        // turn the failure into the likely more helpful DEADLINE_EXCEEDED status.
          MessagesAvailable() {
    }
    }
    checkState(stream != null, "Not started");
      buf.append(seconds);
          StreamOnReady() {
    if (compressorName != null) {
      // start() might not have been called
          && !contextIsDeadlineSource
              return;
    if (cancelCalled) {
        InternalDecompressorRegistry.getRawAdvertisedMessageEncodings(decompressorRegistry);
          && deadlineCancellationExecutor != null) {
  }
  private final ClientStreamProvider clientStreamProvider;
